"use client";

import Link from "next/link";
import { ArrowLeft, User, Phone, Mail, Calendar, Wrench, Star, MapPin } from "lucide-react";

export default function TechnicianPage({ params }: { params: { technicianId: string } }) {
  // Mock technician data
  const technician = {
    id: params.technicianId,
    name: "John Smith",
    email: "john@example.com",
    phone: "(555) 987-6543",
    status: "available",
    rating: 4.8,
    totalJobs: 156,
    completedJobs: 152,
    onTimeRate: 94,
    skills: ["HVAC", "Plumbing", "Electrical"],
    hireDate: "2022-01-15",
  };

  const todayJobs = [
    {
      id: "1",
      customer: "Stacy McAdams",
      address: "13457 Chandler Blvd",
      time: "9:00 AM - 11:00 AM",
      status: "scheduled",
      type: "HVAC",
    },
    {
      id: "2",
      customer: "Mike Johnson",
      address: "1890 Rodney Drive",
      time: "2:00 PM - 4:00 PM",
      status: "scheduled",
      type: "Plumbing",
    },
  ];

  return (
    <div className="space-y-6">
      <div className="flex items-center gap-4">
        <Link
          href="/dashboard/technicians"
          className="rounded-lg border border-border bg-background p-2 hover:bg-accent"
        >
          <ArrowLeft className="h-5 w-5" />
        </Link>
        <div>
          <h1 className="text-3xl font-bold">{technician.name}</h1>
          <p className="text-muted-foreground">Technician Profile</p>
        </div>
      </div>

      <div className="grid gap-6 md:grid-cols-3">
        <div className="md:col-span-2 space-y-6">
          <div className="rounded-lg border border-border bg-card p-6">
            <div className="flex items-start justify-between">
              <div className="flex items-center gap-4">
                <div className="h-20 w-20 rounded-full bg-primary/10 flex items-center justify-center text-2xl font-bold">
                  {technician.name.split(" ").map((n) => n[0]).join("")}
                </div>
                <div>
                  <h2 className="text-xl font-semibold">{technician.name}</h2>
                  <div className="mt-1 flex items-center gap-2">
                    <div className="flex items-center">
                      {Array.from({ length: 5 }).map((_, i) => (
                        <Star
                          key={i}
                          className={`h-4 w-4 ${
                            i < Math.floor(technician.rating)
                              ? "fill-yellow-400 text-yellow-400"
                              : "text-gray-300"
                          }`}
                        />
                      ))}
                    </div>
                    <span className="text-sm text-muted-foreground">{technician.rating}</span>
                  </div>
                  <span className={`mt-2 inline-block rounded-full px-3 py-1 text-xs font-medium ${
                    technician.status === "available"
                      ? "bg-green-100 text-green-800 dark:bg-green-900/20 dark:text-green-400"
                      : "bg-yellow-100 text-yellow-800 dark:bg-yellow-900/20 dark:text-yellow-400"
                  }`}>
                    {technician.status}
                  </span>
                </div>
              </div>
            </div>
          </div>

          <div className="rounded-lg border border-border bg-card p-6">
            <h2 className="mb-4 text-lg font-semibold">Contact Information</h2>
            <div className="space-y-4">
              <div className="flex items-start gap-4">
                <Phone className="mt-1 h-5 w-5 text-muted-foreground" />
                <div>
                  <p className="text-sm font-medium text-muted-foreground">Phone</p>
                  <p className="font-medium">{technician.phone}</p>
                </div>
              </div>
              <div className="flex items-start gap-4">
                <Mail className="mt-1 h-5 w-5 text-muted-foreground" />
                <div>
                  <p className="text-sm font-medium text-muted-foreground">Email</p>
                  <p className="font-medium">{technician.email}</p>
                </div>
              </div>
              <div className="flex items-start gap-4">
                <Calendar className="mt-1 h-5 w-5 text-muted-foreground" />
                <div>
                  <p className="text-sm font-medium text-muted-foreground">Hire Date</p>
                  <p className="font-medium">{new Date(technician.hireDate).toLocaleDateString()}</p>
                </div>
              </div>
            </div>
          </div>

          <div className="rounded-lg border border-border bg-card p-6">
            <h2 className="mb-4 text-lg font-semibold">Today's Schedule</h2>
            <div className="space-y-4">
              {todayJobs.map((job) => (
                <Link
                  key={job.id}
                  href={`/dashboard/jobs/${job.id}`}
                  className="block rounded-lg border border-border p-4 hover:bg-accent/50 transition-colors"
                >
                  <div className="flex items-center justify-between">
                    <div>
                      <div className="flex items-center gap-2">
                        <Wrench className="h-4 w-4 text-muted-foreground" />
                        <p className="font-medium">{job.customer}</p>
                        <span className={`rounded-full px-2 py-0.5 text-xs font-medium ${
                          job.status === "scheduled"
                            ? "bg-blue-100 text-blue-800 dark:bg-blue-900/20 dark:text-blue-400"
                            : ""
                        }`}>
                          {job.status}
                        </span>
                      </div>
                      <div className="mt-1 flex items-center gap-2 text-sm text-muted-foreground">
                        <MapPin className="h-3 w-3" />
                        <span>{job.address}</span>
                      </div>
                      <p className="mt-1 text-sm text-muted-foreground">{job.time}</p>
                    </div>
                  </div>
                </Link>
              ))}
            </div>
          </div>
        </div>

        <div className="space-y-6">
          <div className="rounded-lg border border-border bg-card p-6">
            <h2 className="mb-4 text-lg font-semibold">Performance</h2>
            <div className="space-y-4">
              <div>
                <p className="text-sm text-muted-foreground">Total Jobs</p>
                <p className="text-2xl font-bold">{technician.totalJobs}</p>
              </div>
              <div>
                <p className="text-sm text-muted-foreground">Completed</p>
                <p className="text-2xl font-bold">{technician.completedJobs}</p>
              </div>
              <div>
                <p className="text-sm text-muted-foreground">On-Time Rate</p>
                <p className="text-2xl font-bold">{technician.onTimeRate}%</p>
              </div>
              <div>
                <p className="text-sm text-muted-foreground">Average Rating</p>
                <div className="flex items-center gap-2">
                  <Star className="h-5 w-5 fill-yellow-400 text-yellow-400" />
                  <p className="text-2xl font-bold">{technician.rating}</p>
                </div>
              </div>
            </div>
          </div>

          <div className="rounded-lg border border-border bg-card p-6">
            <h2 className="mb-4 text-lg font-semibold">Skills</h2>
            <div className="flex flex-wrap gap-2">
              {technician.skills.map((skill) => (
                <span
                  key={skill}
                  className="rounded-full bg-primary/10 px-3 py-1 text-sm font-medium text-primary"
                >
                  {skill}
                </span>
              ))}
            </div>
          </div>

          <div className="rounded-lg border border-border bg-card p-6">
            <h2 className="mb-4 text-lg font-semibold">Quick Actions</h2>
            <div className="space-y-2">
              <button className="w-full rounded-lg border border-border bg-background px-4 py-2 text-left text-sm font-medium hover:bg-accent">
                Assign Job
              </button>
              <button className="w-full rounded-lg border border-border bg-background px-4 py-2 text-left text-sm font-medium hover:bg-accent">
                Send Message
              </button>
              <button className="w-full rounded-lg border border-border bg-background px-4 py-2 text-left text-sm font-medium hover:bg-accent">
                View Schedule
              </button>
              <button className="w-full rounded-lg border border-border bg-background px-4 py-2 text-left text-sm font-medium hover:bg-accent">
                Edit Profile
              </button>
            </div>
          </div>
        </div>
      </div>
    </div>
  );
}

