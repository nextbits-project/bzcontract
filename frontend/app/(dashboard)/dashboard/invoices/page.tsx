"use client";

import Link from "next/link";
import { Plus, FileText, Search, Filter, Download } from "lucide-react";

export default function InvoicesPage() {
  const invoices = [
    {
      id: "INV-001",
      customer: "Stacy McAdams",
      jobId: "268033",
      amount: 725.0,
      status: "paid",
      dueDate: "2024-01-20",
      paidDate: "2024-01-18",
      createdAt: "2024-01-15",
    },
    {
      id: "INV-002",
      customer: "Monica Smith",
      jobId: "268034",
      amount: 450.0,
      status: "sent",
      dueDate: "2024-01-25",
      createdAt: "2024-01-16",
    },
    {
      id: "INV-003",
      customer: "Rob Johnson",
      jobId: "268035",
      amount: 320.0,
      status: "overdue",
      dueDate: "2024-01-10",
      createdAt: "2024-01-05",
    },
    {
      id: "INV-004",
      customer: "Wilson Sant",
      jobId: "268036",
      amount: 401.52,
      status: "paid",
      dueDate: "2024-01-22",
      paidDate: "2024-01-20",
      createdAt: "2024-01-15",
    },
  ];

  const getStatusColor = (status: string) => {
    switch (status) {
      case "paid":
        return "bg-green-100 text-green-800 dark:bg-green-900/20 dark:text-green-400";
      case "sent":
        return "bg-blue-100 text-blue-800 dark:bg-blue-900/20 dark:text-blue-400";
      case "overdue":
        return "bg-red-100 text-red-800 dark:bg-red-900/20 dark:text-red-400";
      case "draft":
        return "bg-gray-100 text-gray-800 dark:bg-gray-900/20 dark:text-gray-400";
      default:
        return "bg-gray-100 text-gray-800 dark:bg-gray-900/20 dark:text-gray-400";
    }
  };

  return (
    <div className="space-y-6">
      <div className="flex items-center justify-between">
        <div>
          <h1 className="text-3xl font-bold">Invoices</h1>
          <p className="text-muted-foreground">Manage estimates and invoices</p>
        </div>
        <Link
          href="/dashboard/invoices/create"
          className="flex items-center gap-2 rounded-lg bg-primary px-4 py-2 text-sm font-medium text-primary-foreground hover:bg-primary/90"
        >
          <Plus className="h-4 w-4" />
          Create Invoice
        </Link>
      </div>

      <div className="flex gap-4 rounded-lg border border-border bg-card p-4">
        <div className="relative flex-1">
          <Search className="absolute left-3 top-1/2 h-4 w-4 -translate-y-1/2 text-muted-foreground" />
          <input
            type="search"
            placeholder="Search invoices..."
            className="w-full rounded-lg border border-input bg-background pl-10 pr-4 py-2 text-sm focus:outline-none focus:ring-2 focus:ring-ring"
          />
        </div>
        <button className="flex items-center gap-2 rounded-lg border border-border bg-background px-4 py-2 text-sm font-medium hover:bg-accent">
          <Filter className="h-4 w-4" />
          Filter
        </button>
      </div>

      <div className="rounded-lg border border-border bg-card">
        <div className="overflow-x-auto">
          <table className="w-full">
            <thead className="border-b border-border bg-muted/50">
              <tr>
                <th className="px-6 py-3 text-left text-sm font-medium">Invoice #</th>
                <th className="px-6 py-3 text-left text-sm font-medium">Customer</th>
                <th className="px-6 py-3 text-left text-sm font-medium">Job ID</th>
                <th className="px-6 py-3 text-left text-sm font-medium">Amount</th>
                <th className="px-6 py-3 text-left text-sm font-medium">Status</th>
                <th className="px-6 py-3 text-left text-sm font-medium">Due Date</th>
                <th className="px-6 py-3 text-left text-sm font-medium">Actions</th>
              </tr>
            </thead>
            <tbody className="divide-y divide-border">
              {invoices.map((invoice) => (
                <tr key={invoice.id} className="hover:bg-accent/50 transition-colors">
                  <td className="px-6 py-4">
                    <Link
                      href={`/dashboard/invoices/${invoice.id}`}
                      className="font-medium text-primary hover:underline"
                    >
                      {invoice.id}
                    </Link>
                  </td>
                  <td className="px-6 py-4">{invoice.customer}</td>
                  <td className="px-6 py-4">
                    <Link
                      href={`/dashboard/jobs/${invoice.jobId}`}
                      className="text-primary hover:underline"
                    >
                      #{invoice.jobId}
                    </Link>
                  </td>
                  <td className="px-6 py-4 font-medium">${invoice.amount.toFixed(2)}</td>
                  <td className="px-6 py-4">
                    <span className={`inline-block rounded-full px-3 py-1 text-xs font-medium ${getStatusColor(invoice.status)}`}>
                      {invoice.status}
                    </span>
                  </td>
                  <td className="px-6 py-4 text-sm text-muted-foreground">
                    {new Date(invoice.dueDate).toLocaleDateString()}
                  </td>
                  <td className="px-6 py-4">
                    <div className="flex items-center gap-2">
                      <button className="rounded-lg p-1 hover:bg-accent">
                        <Download className="h-4 w-4" />
                      </button>
                      <Link
                        href={`/dashboard/invoices/${invoice.id}`}
                        className="rounded-lg p-1 hover:bg-accent"
                      >
                        <FileText className="h-4 w-4" />
                      </Link>
                    </div>
                  </td>
                </tr>
              ))}
            </tbody>
          </table>
        </div>
      </div>
    </div>
  );
}

