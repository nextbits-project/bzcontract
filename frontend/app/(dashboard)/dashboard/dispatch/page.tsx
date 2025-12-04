"use client";

import { useState } from "react";
import { Calendar, List, MapPin, Plus, Filter, Search } from "lucide-react";
import Link from "next/link";
import { useRouter } from "next/navigation";
import DispatchMap from "@/components/DispatchMap";


type ViewType = "timeline" | "list" | "map";

export default function DispatchBoardPage() {
  const [view, setView] = useState<ViewType>("timeline");
  const [selectedDate, setSelectedDate] = useState(new Date());
  const router = useRouter();

  const technicians = [
    { id: "1", name: "John Smith", status: "available", jobs: 3 },
    { id: "2", name: "Mike Johnson", status: "busy", jobs: 2 },
    { id: "3", name: "Sarah Williams", status: "available", jobs: 1 },
    { id: "4", name: "David Brown", status: "available", jobs: 4 },
  ];

  const jobs = [
    {
      id: "1",
      customer: "Stacy McAdams",
      address: "13457 Chandler Blvd",
      city: "Los Angeles",
      state: "CA",
      zipCode: "90210",
      phone: "(555) 123-4567",
      time: "9:00 AM - 11:00 AM",
      scheduledHours: "2 hours",
      technician: "John Smith",
      status: "scheduled",
      type: "HVAC",
    },
    {
      id: "2",
      customer: "Monica Smith",
      address: "18130 Oxnard St",
      city: "Los Angeles",
      state: "CA",
      zipCode: "91356",
      phone: "(555) 234-5678",
      time: "11:30 AM - 1:30 PM",
      scheduledHours: "2 hours",
      technician: "Mike Johnson",
      status: "dispatched",
      type: "Plumbing",
    },
    {
      id: "3",
      customer: "Rob Johnson",
      address: "1152 N. Brand Ave",
      city: "Glendale",
      state: "CA",
      zipCode: "91202",
      phone: "(555) 345-6789",
      time: "2:00 PM - 4:00 PM",
      scheduledHours: "2 hours",
      technician: "Sarah Williams",
      status: "in-progress",
      type: "Electrical",
    },
    {
      id: "4",
      customer: "Wilson Sant",
      address: "3198 Silver Lake Blvd",
      city: "Los Angeles",
      state: "CA",
      zipCode: "90039",
      phone: "(555) 456-7890",
      time: "4:30 PM - 6:30 PM",
      scheduledHours: "2 hours",
      technician: "David Brown",
      status: "scheduled",
      type: "HVAC",
    },
    {
      id: "5",
      customer: "Mary Jones",
      address: "555 Herndon Ave",
      city: "Burbank",
      state: "CA",
      zipCode: "91505",
      phone: "(555) 567-8901",
      time: "10:00 AM - 12:00 PM",
      scheduledHours: "2 hours",
      technician: "John Smith",
      status: "scheduled",
      type: "Plumbing",
    },
  ];

  const getStatusColor = (status: string) => {
    switch (status) {
      case "scheduled":
        return "bg-blue-100 text-blue-800 dark:bg-blue-900/20 dark:text-blue-400";
      case "dispatched":
        return "bg-purple-100 text-purple-800 dark:bg-purple-900/20 dark:text-purple-400";
      case "in-progress":
        return "bg-yellow-100 text-yellow-800 dark:bg-yellow-900/20 dark:text-yellow-400";
      case "completed":
        return "bg-green-100 text-green-800 dark:bg-green-900/20 dark:text-green-400";
      default:
        return "bg-gray-100 text-gray-800 dark:bg-gray-900/20 dark:text-gray-400";
    }
  };

  return (
    <div className="space-y-6">
      <div className="flex items-center justify-between">
        <div>
          <h1 className="text-3xl font-bold">Dispatch Board</h1>
          <p className="text-muted-foreground">Manage schedules and assign jobs</p>
        </div>
        <Link
          href="/dashboard/jobs/create"
          className="flex items-center gap-2 rounded-lg bg-primary px-4 py-2 text-sm font-medium text-primary-foreground hover:bg-primary/90"
        >
          <Plus className="h-4 w-4" />
          Book Job
        </Link>
      </div>

      <div className="flex items-center gap-4 rounded-lg border border-border bg-card p-4">
        <div className="flex items-center gap-2">
          <button
            onClick={() => setView("timeline")}
            className={`flex items-center gap-2 rounded-lg px-4 py-2 text-sm font-medium transition-colors ${
              view === "timeline"
                ? "bg-primary text-primary-foreground"
                : "bg-background hover:bg-accent"
            }`}
          >
            <Calendar className="h-4 w-4" />
            Timeline
          </button>
          <button
            onClick={() => setView("list")}
            className={`flex items-center gap-2 rounded-lg px-4 py-2 text-sm font-medium transition-colors ${
              view === "list"
                ? "bg-primary text-primary-foreground"
                : "bg-background hover:bg-accent"
            }`}
          >
            <List className="h-4 w-4" />
            List
          </button>
          <button
            onClick={() => setView("map")}
            className={`flex items-center gap-2 rounded-lg px-4 py-2 text-sm font-medium transition-colors ${
              view === "map"
                ? "bg-primary text-primary-foreground"
                : "bg-background hover:bg-accent"
            }`}
          >
            <MapPin className="h-4 w-4" />
            Map
          </button>
        </div>
        <div className="ml-auto flex items-center gap-2">
          <button className="flex items-center gap-2 rounded-lg border border-border bg-background px-4 py-2 text-sm font-medium hover:bg-accent">
            <Filter className="h-4 w-4" />
            Filter
          </button>
          <div className="relative">
            <Search className="absolute left-3 top-1/2 h-4 w-4 -translate-y-1/2 text-muted-foreground" />
            <input
              type="search"
              placeholder="Search jobs..."
              className="w-64 rounded-lg border border-input bg-background pl-10 pr-4 py-2 text-sm focus:outline-none focus:ring-2 focus:ring-ring"
            />
          </div>
        </div>
      </div>

      {view === "timeline" && (
        <div className="rounded-lg border border-border bg-card">
          <div className="border-b border-border p-4">
            <div className="flex items-center justify-between">
              <h2 className="text-lg font-semibold">Today, {selectedDate.toLocaleDateString()}</h2>
              <div className="flex items-center gap-2">
                <button className="rounded-lg border border-border bg-background px-3 py-1 text-sm hover:bg-accent">
                  ← Prev
                </button>
                <button className="rounded-lg border border-border bg-background px-3 py-1 text-sm hover:bg-accent">
                  Today
                </button>
                <button className="rounded-lg border border-border bg-background px-3 py-1 text-sm hover:bg-accent">
                  Next →
                </button>
              </div>
            </div>
          </div>
          <div className="overflow-x-auto">
            <div className="min-w-[800px]">
              <div className="grid grid-cols-[200px_repeat(12,1fr)] border-b border-border">
                <div className="border-r border-border p-4 font-medium">Technician</div>
                {Array.from({ length: 12 }, (_, i) => (
                  <div key={i} className="border-r border-border p-2 text-center text-sm text-muted-foreground last:border-0">
                    {8 + i}:00
                  </div>
                ))}
              </div>
              {technicians.map((tech) => (
                <div key={tech.id} className="grid grid-cols-[200px_repeat(12,1fr)] border-b border-border last:border-0">
                  <div className="border-r border-border p-4">
                    <div className="flex items-center gap-3">
                      <div className="h-10 w-10 rounded-full bg-primary/10 flex items-center justify-center text-sm font-medium">
                        {tech.name.split(" ").map((n) => n[0]).join("")}
                      </div>
                      <div>
                        <p className="font-medium">{tech.name}</p>
                        <p className="text-xs text-muted-foreground">{tech.status}</p>
                      </div>
                    </div>
                  </div>
                  {Array.from({ length: 12 }, (_, i) => {
                    const job = jobs.find(
                      (j) => j.technician === tech.name && i >= 1 && i <= 2
                    );
                    return (
                      <div
                        key={i}
                        className="border-r border-border p-1 last:border-0"
                      >
                        {job && i === 1 && (
                          <Link
                            href={`/dashboard/jobs/${job.id}`}
                            className="block rounded-lg bg-blue-100 p-2 text-xs hover:bg-blue-200 dark:bg-blue-900/20 dark:hover:bg-blue-900/30"
                            style={{ gridColumn: `span ${2}` }}
                          >
                            <p className="font-medium">{job.customer}</p>
                            <p className="text-muted-foreground">{job.address}</p>
                            <span className={`mt-1 inline-block rounded px-2 py-0.5 text-xs ${getStatusColor(job.status)}`}>
                              {job.status}
                            </span>
                          </Link>
                        )}
                      </div>
                    );
                  })}
                </div>
              ))}
            </div>
          </div>
        </div>
      )}

      {view === "list" && (
        <div className="rounded-lg border border-border bg-card">
          <div className="border-b border-border p-4">
            <h2 className="text-lg font-semibold">All Jobs</h2>
          </div>
          <div className="overflow-x-auto">
            <table className="w-full">
              <thead className="border-b border-border bg-muted/50">
                <tr>
                  <th className="px-6 py-3 text-left text-sm font-medium">Job Type</th>
                  <th className="px-6 py-3 text-left text-sm font-medium">Technician</th>
                  <th className="px-6 py-3 text-left text-sm font-medium">Scheduled Hours</th>
                  <th className="px-6 py-3 text-left text-sm font-medium">Phone Number</th>
                  <th className="px-6 py-3 text-left text-sm font-medium">Address</th>
                  <th className="px-6 py-3 text-left text-sm font-medium">City</th>
                  <th className="px-6 py-3 text-left text-sm font-medium">State</th>
                  <th className="px-6 py-3 text-left text-sm font-medium">Zip Code</th>
                </tr>
              </thead>
              <tbody className="divide-y divide-border">
                {jobs.map((job) => (
                  <tr
                    key={job.id}
                    onClick={() => router.push(`/dashboard/jobs/${job.id}`)}
                    className="hover:bg-accent/50 transition-colors cursor-pointer"
                  >
                    <td className="px-6 py-4">
                      <span className="font-medium">{job.type}</span>
                    </td>
                    <td className="px-6 py-4">
                      <span className="font-medium">{job.technician}</span>
                    </td>
                    <td className="px-6 py-4">
                      <span className="text-muted-foreground">{job.scheduledHours}</span>
                      <div className="text-xs text-muted-foreground mt-1">{job.time}</div>
                    </td>
                    <td className="px-6 py-4">
                      <span className="text-muted-foreground">{job.phone}</span>
                    </td>
                    <td className="px-6 py-4">
                      <span className="font-medium">{job.address}</span>
                    </td>
                    <td className="px-6 py-4">
                      <span className="text-muted-foreground">{job.city}</span>
                    </td>
                    <td className="px-6 py-4">
                      <span className="text-muted-foreground">{job.state}</span>
                    </td>
                    <td className="px-6 py-4">
                      <span className="text-muted-foreground">{job.zipCode}</span>
                    </td>
                  </tr>
                ))}
              </tbody>
            </table>
          </div>
        </div>
      )}

      {view === "map" && (
  <div className="rounded-lg border border-border bg-card">
    <div className="border-b border-border p-4">
      <h2 className="text-lg font-semibold">Map View</h2>
    </div>

    <DispatchMap />
  </div>
)}

    </div>
  );
}

