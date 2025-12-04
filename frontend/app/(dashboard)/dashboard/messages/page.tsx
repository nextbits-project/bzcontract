"use client";

import { useState } from "react";
import { MessageSquare, Send, Search, Filter } from "lucide-react";
import Link from "next/link";

export default function MessagesPage() {
  const [selectedMessage, setSelectedMessage] = useState<string | null>(null);

  const messages = [
    {
      id: "1",
      jobId: "268033",
      sender: "Charles",
      senderType: "technician",
      content: "Completed Job #268033 for $725.00",
      type: "status-update",
      timestamp: "2024-01-15T14:30:00",
      jobCustomer: "Stacy McAdams",
    },
    {
      id: "2",
      jobId: "268033",
      sender: "Charles",
      senderType: "technician",
      content: "Arrived to Job #268033",
      type: "status-update",
      timestamp: "2024-01-15T13:15:00",
      jobCustomer: "Stacy McAdams",
    },
    {
      id: "3",
      jobId: "268034",
      sender: "Mike Johnson",
      senderType: "technician",
      content: "Dispatched to Job #268034",
      type: "status-update",
      timestamp: "2024-01-15T12:00:00",
      jobCustomer: "Monica Smith",
    },
    {
      id: "4",
      jobId: "268035",
      sender: "Customer",
      senderType: "customer",
      content: "When will the technician arrive?",
      type: "message",
      timestamp: "2024-01-15T11:45:00",
      jobCustomer: "Rob Johnson",
    },
    {
      id: "5",
      jobId: "268036",
      sender: "Sarah Williams",
      senderType: "technician",
      content: "Completed Job #268036 for $401.52",
      type: "status-update",
      timestamp: "2024-01-15T10:20:00",
      jobCustomer: "Wilson Sant",
    },
  ];

  const getMessageTypeColor = (type: string) => {
    switch (type) {
      case "status-update":
        return "bg-blue-100 text-blue-800 dark:bg-blue-900/20 dark:text-blue-400";
      case "message":
        return "bg-green-100 text-green-800 dark:bg-green-900/20 dark:text-green-400";
      default:
        return "bg-gray-100 text-gray-800 dark:bg-gray-900/20 dark:text-gray-400";
    }
  };

  return (
    <div className="space-y-6">
      <div>
        <h1 className="text-3xl font-bold">Messages</h1>
        <p className="text-muted-foreground">Dispatch messages between technicians and customers</p>
      </div>

      <div className="flex gap-4 rounded-lg border border-border bg-card p-4">
        <div className="relative flex-1">
          <Search className="absolute left-3 top-1/2 h-4 w-4 -translate-y-1/2 text-muted-foreground" />
          <input
            type="search"
            placeholder="Search messages..."
            className="w-full rounded-lg border border-input bg-background pl-10 pr-4 py-2 text-sm focus:outline-none focus:ring-2 focus:ring-ring"
          />
        </div>
        <button className="flex items-center gap-2 rounded-lg border border-border bg-background px-4 py-2 text-sm font-medium hover:bg-accent">
          <Filter className="h-4 w-4" />
          Filter
        </button>
      </div>

      <div className="grid gap-6 lg:grid-cols-3">
        <div className="lg:col-span-1">
          <div className="rounded-lg border border-border bg-card">
            <div className="border-b border-border p-4">
              <h2 className="font-semibold">Recent Messages</h2>
            </div>
            <div className="divide-y divide-border">
              {messages.map((message) => (
                <button
                  key={message.id}
                  onClick={() => setSelectedMessage(message.id)}
                  className={`w-full p-4 text-left hover:bg-accent/50 transition-colors ${
                    selectedMessage === message.id ? "bg-accent" : ""
                  }`}
                >
                  <div className="flex items-start justify-between">
                    <div className="flex-1">
                      <div className="flex items-center gap-2">
                        <span className={`rounded-full px-2 py-0.5 text-xs font-medium ${getMessageTypeColor(message.type)}`}>
                          {message.type === "status-update" ? "Status" : "Message"}
                        </span>
                        <span className="text-xs text-muted-foreground">{message.sender}</span>
                      </div>
                      <p className="mt-1 text-sm font-medium">{message.jobCustomer}</p>
                      <p className="mt-1 line-clamp-2 text-sm text-muted-foreground">{message.content}</p>
                    </div>
                  </div>
                  <p className="mt-2 text-xs text-muted-foreground">
                    {new Date(message.timestamp).toLocaleString()}
                  </p>
                </button>
              ))}
            </div>
          </div>
        </div>

        <div className="lg:col-span-2">
          {selectedMessage ? (
            <div className="rounded-lg border border-border bg-card">
              <div className="border-b border-border p-4">
                <div className="flex items-center justify-between">
                  <div>
                    <h2 className="font-semibold">
                      {messages.find((m) => m.id === selectedMessage)?.jobCustomer}
                    </h2>
                    <p className="text-sm text-muted-foreground">
                      Job #{messages.find((m) => m.id === selectedMessage)?.jobId}
                    </p>
                  </div>
                  <Link
                    href={`/dashboard/jobs/${messages.find((m) => m.id === selectedMessage)?.jobId}`}
                    className="text-sm text-primary hover:underline"
                  >
                    View Job
                  </Link>
                </div>
              </div>
              <div className="max-h-[500px] space-y-4 overflow-y-auto p-4">
                {messages
                  .filter((m) => m.jobId === messages.find((msg) => msg.id === selectedMessage)?.jobId)
                  .map((message) => (
                    <div
                      key={message.id}
                      className={`flex ${
                        message.senderType === "technician" ? "justify-start" : "justify-end"
                      }`}
                    >
                      <div
                        className={`max-w-[80%] rounded-lg p-3 ${
                          message.senderType === "technician"
                            ? "bg-muted"
                            : "bg-primary text-primary-foreground"
                        }`}
                      >
                        <div className="flex items-center gap-2 mb-1">
                          <span className="text-xs font-medium">{message.sender}</span>
                          <span className={`rounded-full px-2 py-0.5 text-xs ${getMessageTypeColor(message.type)}`}>
                            {message.type === "status-update" ? "Status Update" : "Message"}
                          </span>
                        </div>
                        <p className="text-sm">{message.content}</p>
                        <p className="mt-1 text-xs opacity-70">
                          {new Date(message.timestamp).toLocaleString()}
                        </p>
                      </div>
                    </div>
                  ))}
              </div>
              <div className="border-t border-border p-4">
                <div className="flex gap-2">
                  <input
                    type="text"
                    placeholder="Type a message..."
                    className="flex-1 rounded-lg border border-input bg-background px-4 py-2 text-sm focus:outline-none focus:ring-2 focus:ring-ring"
                  />
                  <button className="rounded-lg bg-primary px-4 py-2 text-primary-foreground hover:bg-primary/90">
                    <Send className="h-4 w-4" />
                  </button>
                </div>
              </div>
            </div>
          ) : (
            <div className="flex h-[500px] items-center justify-center rounded-lg border border-border bg-card">
              <div className="text-center">
                <MessageSquare className="mx-auto h-12 w-12 text-muted-foreground mb-4" />
                <p className="text-muted-foreground">Select a message to view details</p>
              </div>
            </div>
          )}
        </div>
      </div>
    </div>
  );
}

