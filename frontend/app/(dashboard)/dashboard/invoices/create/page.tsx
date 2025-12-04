"use client";

import { useState } from "react";
import Link from "next/link";
import { ArrowLeft, Plus, Trash2 } from "lucide-react";

export default function CreateInvoicePage() {
  const [lineItems, setLineItems] = useState([
    { id: "1", description: "", quantity: 1, unitPrice: 0, type: "labor" },
  ]);

  const [formData, setFormData] = useState({
    customerId: "",
    jobId: "",
    subtotal: 0,
    tax: 0,
    discount: 0,
    total: 0,
    notes: "",
  });

  const addLineItem = () => {
    setLineItems([
      ...lineItems,
      { id: Date.now().toString(), description: "", quantity: 1, unitPrice: 0, type: "labor" },
    ]);
  };

  const removeLineItem = (id: string) => {
    setLineItems(lineItems.filter((item) => item.id !== id));
  };

  const handleSubmit = (e: React.FormEvent) => {
    e.preventDefault();
    alert("Invoice created (UI only)");
  };

  return (
    <div className="space-y-6">
      <div className="flex items-center gap-4">
        <Link
          href="/dashboard/invoices"
          className="rounded-lg border border-border bg-background p-2 hover:bg-accent"
        >
          <ArrowLeft className="h-5 w-5" />
        </Link>
        <div>
          <h1 className="text-3xl font-bold">Create Invoice</h1>
          <p className="text-muted-foreground">Create a new invoice or estimate</p>
        </div>
      </div>

      <form onSubmit={handleSubmit} className="space-y-6">
        <div className="rounded-lg border border-border bg-card p-6">
          <h2 className="mb-4 text-lg font-semibold">Job Information</h2>
          <div className="grid gap-4 md:grid-cols-2">
            <div>
              <label className="mb-2 block text-sm font-medium">Customer</label>
              <select
                required
                className="w-full rounded-lg border border-input bg-background px-4 py-2 focus:outline-none focus:ring-2 focus:ring-ring"
              >
                <option value="">Select customer</option>
                <option value="1">Stacy McAdams</option>
                <option value="2">Monica Smith</option>
                <option value="3">Rob Johnson</option>
              </select>
            </div>
            <div>
              <label className="mb-2 block text-sm font-medium">Job</label>
              <select
                required
                className="w-full rounded-lg border border-input bg-background px-4 py-2 focus:outline-none focus:ring-2 focus:ring-ring"
              >
                <option value="">Select job</option>
                <option value="268033">Job #268033 - Stacy McAdams</option>
                <option value="268034">Job #268034 - Monica Smith</option>
              </select>
            </div>
          </div>
        </div>

        <div className="rounded-lg border border-border bg-card p-6">
          <div className="mb-4 flex items-center justify-between">
            <h2 className="text-lg font-semibold">Line Items</h2>
            <button
              type="button"
              onClick={addLineItem}
              className="flex items-center gap-2 rounded-lg border border-border bg-background px-4 py-2 text-sm font-medium hover:bg-accent"
            >
              <Plus className="h-4 w-4" />
              Add Item
            </button>
          </div>
          <div className="space-y-4">
            <div className="grid grid-cols-12 gap-4 border-b border-border pb-2 text-sm font-medium text-muted-foreground">
              <div className="col-span-4">Description</div>
              <div className="col-span-2">Type</div>
              <div className="col-span-2">Quantity</div>
              <div className="col-span-2">Unit Price</div>
              <div className="col-span-1">Total</div>
              <div className="col-span-1"></div>
            </div>
            {lineItems.map((item) => (
              <div key={item.id} className="grid grid-cols-12 gap-4">
                <div className="col-span-4">
                  <input
                    type="text"
                    placeholder="Item description"
                    className="w-full rounded-lg border border-input bg-background px-4 py-2 text-sm focus:outline-none focus:ring-2 focus:ring-ring"
                  />
                </div>
                <div className="col-span-2">
                  <select className="w-full rounded-lg border border-input bg-background px-4 py-2 text-sm focus:outline-none focus:ring-2 focus:ring-ring">
                    <option value="labor">Labor</option>
                    <option value="part">Part</option>
                    <option value="material">Material</option>
                    <option value="service">Service</option>
                  </select>
                </div>
                <div className="col-span-2">
                  <input
                    type="number"
                    placeholder="1"
                    className="w-full rounded-lg border border-input bg-background px-4 py-2 text-sm focus:outline-none focus:ring-2 focus:ring-ring"
                  />
                </div>
                <div className="col-span-2">
                  <input
                    type="number"
                    placeholder="0.00"
                    step="0.01"
                    className="w-full rounded-lg border border-input bg-background px-4 py-2 text-sm focus:outline-none focus:ring-2 focus:ring-ring"
                  />
                </div>
                <div className="col-span-1 flex items-center text-sm font-medium">$0.00</div>
                <div className="col-span-1">
                  <button
                    type="button"
                    onClick={() => removeLineItem(item.id)}
                    className="rounded-lg p-1 hover:bg-destructive/10"
                  >
                    <Trash2 className="h-4 w-4 text-destructive" />
                  </button>
                </div>
              </div>
            ))}
          </div>
        </div>

        <div className="grid gap-6 md:grid-cols-2">
          <div className="rounded-lg border border-border bg-card p-6">
            <h2 className="mb-4 text-lg font-semibold">Notes</h2>
            <textarea
              rows={6}
              placeholder="Additional notes or terms..."
              className="w-full rounded-lg border border-input bg-background px-4 py-2 focus:outline-none focus:ring-2 focus:ring-ring"
            />
          </div>
          <div className="rounded-lg border border-border bg-card p-6">
            <h2 className="mb-4 text-lg font-semibold">Summary</h2>
            <div className="space-y-3">
              <div className="flex justify-between">
                <span className="text-muted-foreground">Subtotal</span>
                <span className="font-medium">$0.00</span>
              </div>
              <div className="flex justify-between">
                <span className="text-muted-foreground">Tax (8%)</span>
                <span className="font-medium">$0.00</span>
              </div>
              <div className="flex justify-between">
                <span className="text-muted-foreground">Discount</span>
                <span className="font-medium">$0.00</span>
              </div>
              <div className="border-t border-border pt-3">
                <div className="flex justify-between text-lg font-bold">
                  <span>Total</span>
                  <span>$0.00</span>
                </div>
              </div>
            </div>
          </div>
        </div>

        <div className="flex justify-end gap-4">
          <Link
            href="/dashboard/invoices"
            className="rounded-lg border border-border bg-background px-6 py-2 font-medium hover:bg-accent"
          >
            Cancel
          </Link>
          <button
            type="button"
            className="rounded-lg border border-border bg-background px-6 py-2 font-medium hover:bg-accent"
          >
            Save as Draft
          </button>
          <button
            type="submit"
            className="rounded-lg bg-primary px-6 py-2 font-medium text-primary-foreground hover:bg-primary/90"
          >
            Create Invoice
          </button>
        </div>
      </form>
    </div>
  );
}

