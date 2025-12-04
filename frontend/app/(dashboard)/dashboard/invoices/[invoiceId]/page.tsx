"use client";

import Link from "next/link";
import { ArrowLeft, Download, Mail, FileText } from "lucide-react";

export default function InvoiceDetailPage({ params }: { params: { invoiceId: string } }) {
  const invoice = {
    id: params.invoiceId,
    invoiceNumber: "INV-001",
    customer: "Stacy McAdams",
    customerAddress: "13457 Chandler Blvd, Los Angeles, CA 90210",
    jobId: "268033",
    status: "paid",
    lineItems: [
      { description: "AC Repair Service", quantity: 2, unitPrice: 250.0, total: 500.0, type: "labor" },
      { description: "Refrigerant Refill", quantity: 1, unitPrice: 150.0, total: 150.0, type: "part" },
      { description: "Service Call Fee", quantity: 1, unitPrice: 75.0, total: 75.0, type: "service" },
    ],
    subtotal: 725.0,
    tax: 58.0,
    discount: 0,
    total: 783.0,
    dueDate: "2024-01-20",
    paidDate: "2024-01-18",
    createdAt: "2024-01-15",
    notes: "Customer's AC was not working. Repaired compressor and refilled refrigerant.",
  };

  return (
    <div className="space-y-6">
      <div className="flex items-center justify-between">
        <div className="flex items-center gap-4">
          <Link
            href="/dashboard/invoices"
            className="rounded-lg border border-border bg-background p-2 hover:bg-accent"
          >
            <ArrowLeft className="h-5 w-5" />
          </Link>
          <div>
            <h1 className="text-3xl font-bold">Invoice {invoice.invoiceNumber}</h1>
            <p className="text-muted-foreground">{invoice.customer}</p>
          </div>
        </div>
        <div className="flex items-center gap-2">
          <button className="flex items-center gap-2 rounded-lg border border-border bg-background px-4 py-2 font-medium hover:bg-accent">
            <Download className="h-4 w-4" />
            Download PDF
          </button>
          <button className="flex items-center gap-2 rounded-lg border border-border bg-background px-4 py-2 font-medium hover:bg-accent">
            <Mail className="h-4 w-4" />
            Send Email
          </button>
        </div>
      </div>

      <div className="grid gap-6 md:grid-cols-3">
        <div className="md:col-span-2 rounded-lg border border-border bg-card p-6">
          <div className="mb-6">
            <h2 className="text-lg font-semibold mb-4">Invoice Details</h2>
            <div className="grid gap-4 md:grid-cols-2">
              <div>
                <p className="text-sm text-muted-foreground">Invoice Number</p>
                <p className="font-medium">{invoice.invoiceNumber}</p>
              </div>
              <div>
                <p className="text-sm text-muted-foreground">Status</p>
                <span className="inline-block rounded-full bg-green-100 px-3 py-1 text-xs font-medium text-green-800 dark:bg-green-900/20 dark:text-green-400">
                  {invoice.status}
                </span>
              </div>
              <div>
                <p className="text-sm text-muted-foreground">Due Date</p>
                <p className="font-medium">{new Date(invoice.dueDate).toLocaleDateString()}</p>
              </div>
              <div>
                <p className="text-sm text-muted-foreground">Paid Date</p>
                <p className="font-medium">{invoice.paidDate ? new Date(invoice.paidDate).toLocaleDateString() : "N/A"}</p>
              </div>
            </div>
          </div>

          <div className="mb-6">
            <h3 className="font-semibold mb-2">Bill To</h3>
            <p className="font-medium">{invoice.customer}</p>
            <p className="text-sm text-muted-foreground">{invoice.customerAddress}</p>
          </div>

          <div className="mb-6">
            <h3 className="font-semibold mb-4">Line Items</h3>
            <div className="overflow-x-auto">
              <table className="w-full">
                <thead className="border-b border-border">
                  <tr>
                    <th className="px-4 py-2 text-left text-sm font-medium">Description</th>
                    <th className="px-4 py-2 text-left text-sm font-medium">Type</th>
                    <th className="px-4 py-2 text-left text-sm font-medium">Qty</th>
                    <th className="px-4 py-2 text-left text-sm font-medium">Unit Price</th>
                    <th className="px-4 py-2 text-right text-sm font-medium">Total</th>
                  </tr>
                </thead>
                <tbody className="divide-y divide-border">
                  {invoice.lineItems.map((item, index) => (
                    <tr key={index}>
                      <td className="px-4 py-2">{item.description}</td>
                      <td className="px-4 py-2 capitalize">{item.type}</td>
                      <td className="px-4 py-2">{item.quantity}</td>
                      <td className="px-4 py-2">${item.unitPrice.toFixed(2)}</td>
                      <td className="px-4 py-2 text-right font-medium">${item.total.toFixed(2)}</td>
                    </tr>
                  ))}
                </tbody>
              </table>
            </div>
          </div>

          <div className="border-t border-border pt-4">
            <div className="ml-auto max-w-xs space-y-2">
              <div className="flex justify-between">
                <span className="text-muted-foreground">Subtotal</span>
                <span className="font-medium">${invoice.subtotal.toFixed(2)}</span>
              </div>
              <div className="flex justify-between">
                <span className="text-muted-foreground">Tax (8%)</span>
                <span className="font-medium">${invoice.tax.toFixed(2)}</span>
              </div>
              {invoice.discount > 0 && (
                <div className="flex justify-between">
                  <span className="text-muted-foreground">Discount</span>
                  <span className="font-medium">-${invoice.discount.toFixed(2)}</span>
                </div>
              )}
              <div className="border-t border-border pt-2">
                <div className="flex justify-between text-lg font-bold">
                  <span>Total</span>
                  <span>${invoice.total.toFixed(2)}</span>
                </div>
              </div>
            </div>
          </div>

          {invoice.notes && (
            <div className="mt-6 border-t border-border pt-4">
              <h3 className="font-semibold mb-2">Notes</h3>
              <p className="text-sm text-muted-foreground">{invoice.notes}</p>
            </div>
          )}
        </div>

        <div className="space-y-6">
          <div className="rounded-lg border border-border bg-card p-6">
            <h2 className="mb-4 text-lg font-semibold">Quick Actions</h2>
            <div className="space-y-2">
              <Link
                href={`/dashboard/jobs/${invoice.jobId}`}
                className="block w-full rounded-lg border border-border bg-background px-4 py-2 text-left text-sm font-medium hover:bg-accent"
              >
                View Job
              </Link>
              <Link
                href={`/dashboard/customers/${invoice.customer}`}
                className="block w-full rounded-lg border border-border bg-background px-4 py-2 text-left text-sm font-medium hover:bg-accent"
              >
                View Customer
              </Link>
              <button className="w-full rounded-lg border border-border bg-background px-4 py-2 text-left text-sm font-medium hover:bg-accent">
                Edit Invoice
              </button>
              <button className="w-full rounded-lg border border-border bg-background px-4 py-2 text-left text-sm font-medium hover:bg-accent">
                Mark as Paid
              </button>
            </div>
          </div>
        </div>
      </div>
    </div>
  );
}

