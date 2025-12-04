"use client";
import { useEffect, useRef, useState } from "react";
import mapboxgl from "mapbox-gl";
import "mapbox-gl/dist/mapbox-gl.css";

mapboxgl.accessToken = "pk.eyJ1IjoiY29zbW9iZWluZyIsImEiOiJjbWI2dTZ4dHEwM3dnMmpzMWNpd21oNnZiIn0.18aYlP-Gx9OfIBzXwA3ndA";

export default function DispatchMap() {
  const mapContainer = useRef<HTMLDivElement | null>(null);
  const mapRef = useRef<mapboxgl.Map | null>(null);
  const markersRef = useRef<mapboxgl.Marker[]>([]);
  const [markersData, setMarkersData] = useState([]);
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState<string | null>(null);

  // Fetch data from API
  useEffect(() => {
    setLoading(true);
    setError(null);
    
    fetch("http://192.168.1.2:8085/map/map-data")
      .then((res) => {
        if (!res.ok) {
          throw new Error(`HTTP error! status: ${res.status}`);
        }
        return res.json();
      })
      .then((data) => {
        console.log("Received data:", data);
        setMarkersData(data.data || []);
        setLoading(false);
      })
      .catch((err) => {
        console.error("Error fetching map data:", err);
        setError(err.message);
        setLoading(false);
      });
  }, []);

  // Initialize map and add markers
  useEffect(() => {
    if (!mapContainer.current) return;

    // Initialize map only once
    if (!mapRef.current) {
      mapRef.current = new mapboxgl.Map({
        container: mapContainer.current,
        style: "mapbox://styles/mapbox/streets-v11",
        center: [77.3910, 28.5355], // Noida default
        zoom: 10,
      });

      // Add navigation controls
      mapRef.current.addControl(new mapboxgl.NavigationControl(), 'top-right');
    }

    const map = mapRef.current;

    // Wait for map to load before adding markers
    map.on("load", () => {
      if (markersData.length === 0) return;

      // Clear existing markers
      markersRef.current.forEach((marker) => marker.remove());
      markersRef.current = [];

      // Remove existing line layers
      markersData.forEach((job: any) => {
        const lineId = `line-${job.jobId}`;
        if (map.getLayer(lineId)) {
          map.removeLayer(lineId);
        }
        if (map.getSource(lineId)) {
          map.removeSource(lineId);
        }
      });

      const bounds = new mapboxgl.LngLatBounds();

      markersData.forEach((job: any) => {
        console.log("Processing job:", job);

        // Validate coordinates
        if (!job.customerLng || !job.customerLat || !job.serviceManLng || !job.serviceManLat) {
          console.warn("Invalid coordinates for job:", job);
          return;
        }

        // Customer Marker (Blue) with permanent label
        const customerEl = document.createElement('div');
        customerEl.className = 'custom-marker';
        customerEl.innerHTML = `
          <div style="display: flex; flex-direction: column; align-items: center;">
            <div style="background: white; padding: 4px 8px; border-radius: 4px; box-shadow: 0 2px 4px rgba(0,0,0,0.2); white-space: nowrap; margin-bottom: 4px; font-size: 12px; font-weight: 600; color: #1e40af;">
              👤 ${job.customerName}
            </div>
            <div style="width: 30px; height: 30px; background: #3B82F6; border: 3px solid white; border-radius: 50%; box-shadow: 0 2px 6px rgba(0,0,0,0.3); cursor: pointer;"></div>
          </div>
        `;

        const customerMarker = new mapboxgl.Marker({ element: customerEl })
          .setLngLat([job.customerLng, job.customerLat])
          .setPopup(
            new mapboxgl.Popup({ offset: 25 }).setHTML(`
              <div style="padding: 8px;">
                <strong style="color: #1e40af;">Customer</strong><br/>
                <strong>${job.customerName}</strong><br/>
                <span style="font-size: 12px;">${job.customerAddress}</span>
              </div>
            `)
          )
          .addTo(map);

        markersRef.current.push(customerMarker);
        bounds.extend([job.customerLng, job.customerLat]);

        // Technician Marker (Red) with permanent label
        const techEl = document.createElement('div');
        techEl.className = 'custom-marker';
        techEl.innerHTML = `
          <div style="display: flex; flex-direction: column; align-items: center;">
            <div style="background: white; padding: 4px 8px; border-radius: 4px; box-shadow: 0 2px 4px rgba(0,0,0,0.2); white-space: nowrap; margin-bottom: 4px; font-size: 12px; font-weight: 600; color: #dc2626;">
              🔧 ${job.serviceManName}
            </div>
            <div style="width: 30px; height: 30px; background: #EF4444; border: 3px solid white; border-radius: 50%; box-shadow: 0 2px 6px rgba(0,0,0,0.3); cursor: pointer;"></div>
          </div>
        `;

        const techMarker = new mapboxgl.Marker({ element: techEl })
          .setLngLat([job.serviceManLng, job.serviceManLat])
          .setPopup(
            new mapboxgl.Popup({ offset: 25 }).setHTML(`
              <div style="padding: 8px;">
                <strong style="color: #dc2626;">Technician</strong><br/>
                <strong>${job.serviceManName}</strong><br/>
                <span style="font-size: 12px;">${job.serviceManAddress}</span>
              </div>
            `)
          )
          .addTo(map);

        markersRef.current.push(techMarker);
        bounds.extend([job.serviceManLng, job.serviceManLat]);

        // Add line between technician and customer
        const lineId = `line-${job.jobId}`;
        
        map.addSource(lineId, {
          type: "geojson",
          data: {
            type: "Feature",
            properties: {},
            geometry: {
              type: "LineString",
              coordinates: [
                [job.serviceManLng, job.serviceManLat],
                [job.customerLng, job.customerLat],
              ],
            },
          },
        });

        map.addLayer({
          id: lineId,
          type: "line",
          source: lineId,
          paint: {
            "line-color": "#10B981",
            "line-width": 3,
            "line-dasharray": [2, 2],
          },
        });
      });

      // Fit map to show all markers
      if (markersData.length > 0) {
        map.fitBounds(bounds, {
          padding: 50,
          maxZoom: 15,
        });
      }
    });

    // Cleanup
    return () => {
      markersRef.current.forEach((marker) => marker.remove());
      markersRef.current = [];
    };
  }, [markersData]);

  if (loading) {
    return (
      <div className="h-[600px] w-full rounded-lg bg-gray-100 dark:bg-gray-800 flex items-center justify-center">
        <div className="text-center">
          <div className="animate-spin rounded-full h-12 w-12 border-b-2 border-blue-600 mx-auto mb-4"></div>
          <p className="text-gray-600 dark:text-gray-400">Loading map data...</p>
        </div>
      </div>
    );
  }

  if (error) {
    return (
      <div className="h-[600px] w-full rounded-lg bg-red-50 dark:bg-red-900/20 flex items-center justify-center">
        <div className="text-center p-6">
          <svg className="w-12 h-12 text-red-600 mx-auto mb-4" fill="none" stroke="currentColor" viewBox="0 0 24 24">
            <path strokeLinecap="round" strokeLinejoin="round" strokeWidth={2} d="M12 8v4m0 4h.01M21 12a9 9 0 11-18 0 9 9 0 0118 0z" />
          </svg>
          <h3 className="text-lg font-semibold text-red-800 dark:text-red-400 mb-2">Failed to load map data</h3>
          <p className="text-sm text-red-600 dark:text-red-400 mb-4">{error}</p>
          <button 
            onClick={() => window.location.reload()} 
            className="px-4 py-2 bg-red-600 text-white rounded-lg hover:bg-red-700 transition-colors"
          >
            Retry
          </button>
        </div>
      </div>
    );
  }

  if (markersData.length === 0) {
    return (
      <div className="h-[600px] w-full rounded-lg bg-gray-100 dark:bg-gray-800 flex items-center justify-center">
        <div className="text-center">
          <svg className="w-12 h-12 text-gray-400 mx-auto mb-4" fill="none" stroke="currentColor" viewBox="0 0 24 24">
            <path strokeLinecap="round" strokeLinejoin="round" strokeWidth={2} d="M9 20l-5.447-2.724A1 1 0 013 16.382V5.618a1 1 0 011.447-.894L9 7m0 13l6-3m-6 3V7m6 10l4.553 2.276A1 1 0 0021 18.382V7.618a1 1 0 00-.553-.894L15 4m0 13V4m0 0L9 7" />
          </svg>
          <p className="text-gray-600 dark:text-gray-400">No jobs to display on map</p>
        </div>
      </div>
    );
  }

  return (
    <div className="relative">
      <div ref={mapContainer} className="h-[600px] w-full rounded-lg overflow-hidden" />
      <div className="absolute top-4 left-4 bg-white dark:bg-gray-800 rounded-lg shadow-lg p-3 text-sm">
        <div className="flex items-center gap-2 mb-2">
          <div className="w-3 h-3 rounded-full bg-blue-600"></div>
          <span>Customer</span>
        </div>
        <div className="flex items-center gap-2 mb-2">
          <div className="w-3 h-3 rounded-full bg-red-600"></div>
          <span>Technician</span>
        </div>
        <div className="flex items-center gap-2">
          <div className="w-6 h-0.5 bg-green-600" style={{ borderTop: "2px dashed" }}></div>
          <span>Route</span>
        </div>
        <div className="mt-2 pt-2 border-t border-gray-200 dark:border-gray-700">
          <strong>{markersData.length}</strong> active jobs
        </div>
      </div>
    </div>
  );
}