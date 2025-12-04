"use client";

import { useState } from "react";
import Link from "next/link";
import { ArrowLeft, Calendar, Clock, User, MapPin, Phone, Mail, Edit, MessageSquare } from "lucide-react";

export default function JobDetailsPage({ params }: { params: { jobId: string } }) {
  const [showReschedule, setShowReschedule] = useState(false);

  // Mock job data
  const job = {
    id: params.jobId,
    customerName: "Stacy McAdams",
    customerEmail: "stacy@example.com",
    customerPhone: "(555) 123-4567",
    address: "13457 Chandler Blvd, Los Angeles, CA 90210",
    jobType: "HVAC",
    priority: "high",
    status: "scheduled",
    scheduledStart: "2024-01-15T09:00:00",
    scheduledEnd: "2024-01-15T11:00:00",
    description: "Customer's AC is not working again. Needs urgent repair.",
    assignedTechnician: "John Smith",
    createdAt: "2024-01-14T10:00:00",
  };

  return (
    <div className="space-y-6">
      <div className="flex items-center justify-between">
        <div className="flex items-center gap-4">
          <Link
            href="/dashboard/dispatch"
            className="rounded-lg border border-border bg-background p-2 hover:bg-accent"
          >
            <ArrowLeft className="h-5 w-5" />
          </Link>
          <div>
            <h1 className="text-3xl font-bold">Job #{job.id}</h1>
            <p className="text-muted-foreground">{job.customerName}</p>
          </div>
        </div>
        <div className="flex items-center gap-2">
          <button
            onClick={() => setShowReschedule(true)}
            className="flex items-center gap-2 rounded-lg border border-border bg-background px-4 py-2 font-medium hover:bg-accent"
          >
            <Edit className="h-4 w-4" />
            Reschedule
          </button>
          <Link
            href={`/dashboard/customers/${job.id}`}
            className="flex items-center gap-2 rounded-lg bg-primary px-4 py-2 font-medium text-primary-foreground hover:bg-primary/90"
          >
            <MessageSquare className="h-4 w-4" />
            View Customer
          </Link>
        </div>
      </div>

      <div className="grid gap-6 md:grid-cols-3">
        <div className="md:col-span-2 space-y-6">
          <div className="rounded-lg border border-border bg-card p-6">
            <h2 className="mb-4 text-lg font-semibold">Job Information</h2>
            <div className="space-y-4">
              <div className="flex items-start gap-4">
                <User className="mt-1 h-5 w-5 text-muted-foreground" />
                <div>
                  <p className="text-sm font-medium text-muted-foreground">Customer</p>
                  <p className="font-medium">{job.customerName}</p>
                </div>
              </div>
              <div className="flex items-start gap-4">
                <MapPin className="mt-1 h-5 w-5 text-muted-foreground" />
                <div>
                  <p className="text-sm font-medium text-muted-foreground">Address</p>
                  <p className="font-medium">{job.address}</p>
                </div>
              </div>
              <div className="flex items-start gap-4">
                <Phone className="mt-1 h-5 w-5 text-muted-foreground" />
                <div>
                  <p className="text-sm font-medium text-muted-foreground">Phone</p>
                  <p className="font-medium">{job.customerPhone}</p>
                </div>
              </div>
              <div className="flex items-start gap-4">
                <Mail className="mt-1 h-5 w-5 text-muted-foreground" />
                <div>
                  <p className="text-sm font-medium text-muted-foreground">Email</p>
                  <p className="font-medium">{job.customerEmail}</p>
                </div>
              </div>
              <div className="flex items-start gap-4">
                <Calendar className="mt-1 h-5 w-5 text-muted-foreground" />
                <div>
                  <p className="text-sm font-medium text-muted-foreground">Scheduled Time</p>
                  <p className="font-medium">
                    {new Date(job.scheduledStart).toLocaleString()} - {new Date(job.scheduledEnd).toLocaleTimeString()}
                  </p>
                </div>
              </div>
              <div className="flex items-start gap-4">
                <Clock className="mt-1 h-5 w-5 text-muted-foreground" />
                <div>
                  <p className="text-sm font-medium text-muted-foreground">Assigned Technician</p>
                  <p className="font-medium">{job.assignedTechnician}</p>
                </div>
              </div>
            </div>
          </div>

          <div className="rounded-lg border border-border bg-card p-6">
            <h2 className="mb-4 text-lg font-semibold">Description</h2>
            <p className="text-muted-foreground">{job.description}</p>
          </div>
        </div>

        <div className="space-y-6">
          <div className="rounded-lg border border-border bg-card p-6">
            <h2 className="mb-4 text-lg font-semibold">Status</h2>
            <div className="space-y-4">
              <div>
                <p className="mb-2 text-sm font-medium text-muted-foreground">Current Status</p>
                <span className="inline-block rounded-full bg-blue-100 px-3 py-1 text-sm font-medium text-blue-800 dark:bg-blue-900/20 dark:text-blue-400">
                  {job.status}
                </span>
              </div>
              <div>
                <p className="mb-2 text-sm font-medium text-muted-foreground">Priority</p>
                <span className="inline-block rounded-full bg-red-100 px-3 py-1 text-sm font-medium text-red-800 dark:bg-red-900/20 dark:text-red-400">
                  {job.priority}
                </span>
              </div>
              <div>
                <p className="mb-2 text-sm font-medium text-muted-foreground">Job Type</p>
                <span className="inline-block rounded-full bg-gray-100 px-3 py-1 text-sm font-medium text-gray-800 dark:bg-gray-900/20 dark:text-gray-400">
                  {job.jobType}
                </span>
              </div>
            </div>
          </div>

          <div className="rounded-lg border border-border bg-card p-6">
            <h2 className="mb-4 text-lg font-semibold">Quick Actions</h2>
            <div className="space-y-2">
              <button className="w-full rounded-lg border border-border bg-background px-4 py-2 text-left text-sm font-medium hover:bg-accent">
                Assign Technician
              </button>
              <button className="w-full rounded-lg border border-border bg-background px-4 py-2 text-left text-sm font-medium hover:bg-accent">
                Send Message
              </button>
              <button className="w-full rounded-lg border border-border bg-background px-4 py-2 text-left text-sm font-medium hover:bg-accent">
                Create Estimate
              </button>
              <button className="w-full rounded-lg border border-border bg-background px-4 py-2 text-left text-sm font-medium hover:bg-accent">
                View Invoice
              </button>
            </div>
          </div>
        </div>
      </div>

      {showReschedule && (
        <div className="fixed inset-0 z-50 flex items-center justify-center bg-black/50">
          <div className="w-full max-w-md rounded-lg border border-border bg-card p-6">
            <h2 className="mb-4 text-lg font-semibold">Reschedule Job</h2>
            <div className="space-y-4">
              <div>
                <label className="mb-2 block text-sm font-medium">New Date</label>
                <input
                  type="date"
                  className="w-full rounded-lg border border-input bg-background px-4 py-2 focus:outline-none focus:ring-2 focus:ring-ring"
                />
              </div>
              <div>
                <label className="mb-2 block text-sm font-medium">New Time</label>
                <input
                  type="time"
                  className="w-full rounded-lg border border-input bg-background px-4 py-2 focus:outline-none focus:ring-2 focus:ring-ring"
                />
              </div>
              <div>
                <label className="mb-2 block text-sm font-medium">Reason (Optional)</label>
                <textarea
                  rows={3}
                  className="w-full rounded-lg border border-input bg-background px-4 py-2 focus:outline-none focus:ring-2 focus:ring-ring"
                  placeholder="Reason for rescheduling..."
                />
              </div>
              <div className="flex justify-end gap-2">
                <button
                  onClick={() => setShowReschedule(false)}
                  className="rounded-lg border border-border bg-background px-4 py-2 font-medium hover:bg-accent"
                >
                  Cancel
                </button>
                <button
                  onClick={() => {
                    alert("Job rescheduled (UI only)");
                    setShowReschedule(false);
                  }}
                  className="rounded-lg bg-primary px-4 py-2 font-medium text-primary-foreground hover:bg-primary/90"
                >
                  Reschedule
                </button>
              </div>
            </div>
          </div>
        </div>
      )}
    </div>
  );
}

