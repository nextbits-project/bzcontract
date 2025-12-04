"use client";

import { useEffect, useState } from "react";
import Link from "next/link";
import { Search, Plus, Phone, Mail } from "lucide-react";

interface Technician {
  id: number;
  name: string;
  email: string;
  phone: string;
  skills: string;
  availabilityStatus: string;
  rating: number;
  completedJobsCount: number | null;
}

export default function TechniciansPage() {
  const [technicians, setTechnicians] = useState<Technician[]>([]);
  const [loading, setLoading] = useState(true);

  useEffect(() => {
    fetch("http://192.168.1.2:8085/service-man/all")
      .then((res) => res.json())
      .then((data) => {
        // Map API data to the format we need
        const formattedTechnicians = data.data.map((t: any) => ({
          id: t.id,
          name: t.name,
          email: t.email,
          phone: t.phone,
          skills: t.skills,
          availabilityStatus: t.availabilityStatus.toLowerCase(),
          rating: t.rating,
          completedJobsCount: t.completedJobsCount || 0,
        }));
        setTechnicians(formattedTechnicians);
        setLoading(false);
      })
      .catch((err) => {
        console.error("Failed to fetch technicians:", err);
        setLoading(false);
      });
  }, []);

  const getStatusColor = (status: string) => {
    switch (status) {
      case "available":
        return "bg-green-100 text-green-800 dark:bg-green-900/20 dark:text-green-400";
      case "busy":
        return "bg-yellow-100 text-yellow-800 dark:bg-yellow-900/20 dark:text-yellow-400";
      case "offline":
        return "bg-gray-100 text-gray-800 dark:bg-gray-900/20 dark:text-gray-400";
      default:
        return "bg-gray-100 text-gray-800 dark:bg-gray-900/20 dark:text-gray-400";
    }
  };

  if (loading) return <p>Loading technicians...</p>;

  return (
    <div className="space-y-6">
      <div className="flex items-center justify-between">
        <div>
          <h1 className="text-3xl font-bold">Technicians</h1>
          <p className="text-muted-foreground">Manage technician profiles</p>
        </div>
        <Link href="/dashboard/technicians/add">
  <button className="flex items-center gap-2 rounded-lg bg-primary px-4 py-2 text-sm font-medium text-primary-foreground hover:bg-primary/90">
    <Plus className="h-4 w-4" />
    Add Technician
  </button>
</Link>

      </div>

      <div className="flex gap-4 rounded-lg border border-border bg-card p-4">
        <div className="relative flex-1">
          <Search className="absolute left-3 top-1/2 h-4 w-4 -translate-y-1/2 text-muted-foreground" />
          <input
            type="search"
            placeholder="Search technicians..."
            className="w-full rounded-lg border border-input bg-background pl-10 pr-4 py-2 text-sm focus:outline-none focus:ring-2 focus:ring-ring"
          />
        </div>
      </div>

      <div className="grid gap-4 md:grid-cols-2 lg:grid-cols-3">
        {technicians.map((technician) => (
          <Link
            key={technician.id}
            href={`/dashboard/technicians/${technician.id}`}
            className="rounded-lg border border-border bg-card p-6 hover:bg-accent/50 transition-colors"
          >
            <div className="flex items-start justify-between">
              <div className="flex items-center gap-3">
                <div className="h-12 w-12 rounded-full bg-primary/10 flex items-center justify-center text-lg font-bold">
                  {technician.name
                    .split(" ")
                    .map((n) => n[0])
                    .join("")}
                </div>
                <div>
                  <h3 className="font-semibold">{technician.name}</h3>
                  <div className="mt-1 flex items-center gap-2">
                    <span
                      className={`rounded-full px-2 py-0.5 text-xs font-medium ${getStatusColor(
                        technician.availabilityStatus
                      )}`}
                    >
                      {technician.availabilityStatus}
                    </span>
                    <span className="text-sm text-muted-foreground">
                      ⭐ {technician.rating}
                    </span>
                  </div>
                </div>
              </div>
            </div>

            <div className="mt-4 space-y-2">
              <div className="flex items-center gap-2 text-sm text-muted-foreground">
                <Phone className="h-4 w-4" />
                <span>{technician.phone}</span>
              </div>
              <div className="flex items-center gap-2 text-sm text-muted-foreground">
                <Mail className="h-4 w-4" />
                <span>{technician.email}</span>
              </div>
            </div>

            <div className="mt-4 flex flex-wrap gap-2">
              {technician.skills.split(",").map((skill) => (
                <span
                  key={skill}
                  className="rounded-full bg-primary/10 px-2 py-1 text-xs font-medium text-primary"
                >
                  {skill}
                </span>
              ))}
            </div>

            <div className="mt-4 border-t border-border pt-4">
              <p className="text-sm text-muted-foreground">
                Total Jobs Completed
              </p>
              <p className="text-lg font-semibold">
                {technician.completedJobsCount}
              </p>
            </div>
          </Link>
        ))}
      </div>
    </div>
  );
}
