"use client";

import Link from "next/link";
import { ArrowLeft, User, Phone, Mail, MapPin, Calendar, Wrench, MessageSquare } from "lucide-react";

export default function CustomerPage({ params }: { params: { customerId: string } }) {
  // Mock customer data
  const customer = {
    id: params.customerId,
    name: "Stacy McAdams",
    email: "stacy@example.com",
    phone: "(555) 123-4567",
    address: "13457 Chandler Blvd, Los Angeles, CA 90210",
    preferredContact: "phone",
    notes: "Prefers morning appointments. Has pets - please be careful.",
  };

  const jobs = [
    {
      id: "1",
      type: "HVAC",
      status: "completed",
      date: "2024-01-10",
      technician: "John Smith",
      amount: "$450.00",
    },
    {
      id: "2",
      type: "HVAC",
      status: "scheduled",
      date: "2024-01-15",
      technician: "John Smith",
      amount: "Pending",
    },
    {
      id: "3",
      type: "Plumbing",
      status: "completed",
      date: "2023-12-20",
      technician: "Mike Johnson",
      amount: "$275.00",
    },
  ];

  return (
    <div className="space-y-6">
      <div className="flex items-center gap-4">
        <Link
          href="/dashboard/customers"
          className="rounded-lg border border-border bg-background p-2 hover:bg-accent"
        >
          <ArrowLeft className="h-5 w-5" />
        </Link>
        <div>
          <h1 className="text-3xl font-bold">{customer.name}</h1>
          <p className="text-muted-foreground">Customer Profile</p>
        </div>
      </div>

      <div className="grid gap-6 md:grid-cols-3">
        <div className="md:col-span-2 space-y-6">
          <div className="rounded-lg border border-border bg-card p-6">
            <h2 className="mb-4 text-lg font-semibold">Contact Information</h2>
            <div className="space-y-4">
              <div className="flex items-start gap-4">
                <User className="mt-1 h-5 w-5 text-muted-foreground" />
                <div>
                  <p className="text-sm font-medium text-muted-foreground">Name</p>
                  <p className="font-medium">{customer.name}</p>
                </div>
              </div>
              <div className="flex items-start gap-4">
                <Phone className="mt-1 h-5 w-5 text-muted-foreground" />
                <div>
                  <p className="text-sm font-medium text-muted-foreground">Phone</p>
                  <p className="font-medium">{customer.phone}</p>
                </div>
              </div>
              <div className="flex items-start gap-4">
                <Mail className="mt-1 h-5 w-5 text-muted-foreground" />
                <div>
                  <p className="text-sm font-medium text-muted-foreground">Email</p>
                  <p className="font-medium">{customer.email}</p>
                </div>
              </div>
              <div className="flex items-start gap-4">
                <MapPin className="mt-1 h-5 w-5 text-muted-foreground" />
                <div>
                  <p className="text-sm font-medium text-muted-foreground">Address</p>
                  <p className="font-medium">{customer.address}</p>
                </div>
              </div>
            </div>
          </div>

          <div className="rounded-lg border border-border bg-card p-6">
            <h2 className="mb-4 text-lg font-semibold">Service History</h2>
            <div className="space-y-4">
              {jobs.map((job) => (
                <Link
                  key={job.id}
                  href={`/dashboard/jobs/${job.id}`}
                  className="block rounded-lg border border-border p-4 hover:bg-accent/50 transition-colors"
                >
                  <div className="flex items-center justify-between">
                    <div>
                      <div className="flex items-center gap-2">
                        <Wrench className="h-4 w-4 text-muted-foreground" />
                        <p className="font-medium">{job.type}</p>
                        <span className={`rounded-full px-2 py-0.5 text-xs font-medium ${
                          job.status === "completed"
                            ? "bg-green-100 text-green-800 dark:bg-green-900/20 dark:text-green-400"
                            : "bg-blue-100 text-blue-800 dark:bg-blue-900/20 dark:text-blue-400"
                        }`}>
                          {job.status}
                        </span>
                      </div>
                      <p className="mt-1 text-sm text-muted-foreground">
                        {new Date(job.date).toLocaleDateString()} • {job.technician}
                      </p>
                    </div>
                    <p className="font-medium">{job.amount}</p>
                  </div>
                </Link>
              ))}
            </div>
          </div>

          <div className="rounded-lg border border-border bg-card p-6">
            <h2 className="mb-4 text-lg font-semibold">Notes</h2>
            <p className="text-muted-foreground">{customer.notes}</p>
          </div>
        </div>

        <div className="space-y-6">
          <div className="rounded-lg border border-border bg-card p-6">
            <h2 className="mb-4 text-lg font-semibold">Quick Actions</h2>
            <div className="space-y-2">
              <Link
                href={`/dashboard/jobs/create?customer=${customer.id}`}
                className="block w-full rounded-lg border border-border bg-background px-4 py-2 text-left text-sm font-medium hover:bg-accent"
              >
                Book New Job
              </Link>
              <button className="w-full rounded-lg border border-border bg-background px-4 py-2 text-left text-sm font-medium hover:bg-accent">
                Send Message
              </button>
              <button className="w-full rounded-lg border border-border bg-background px-4 py-2 text-left text-sm font-medium hover:bg-accent">
                View Invoices
              </button>
              <button className="w-full rounded-lg border border-border bg-background px-4 py-2 text-left text-sm font-medium hover:bg-accent">
                Edit Customer
              </button>
            </div>
          </div>

          <div className="rounded-lg border border-border bg-card p-6">
            <h2 className="mb-4 text-lg font-semibold">Statistics</h2>
            <div className="space-y-4">
              <div>
                <p className="text-sm text-muted-foreground">Total Jobs</p>
                <p className="text-2xl font-bold">{jobs.length}</p>
              </div>
              <div>
                <p className="text-sm text-muted-foreground">Total Spent</p>
                <p className="text-2xl font-bold">$725.00</p>
              </div>
              <div>
                <p className="text-sm text-muted-foreground">Last Service</p>
                <p className="font-medium">{new Date(jobs[0].date).toLocaleDateString()}</p>
              </div>
            </div>
          </div>
        </div>
      </div>
    </div>
  );
}

