// TypeScript Types and Interfaces for Job Scheduler
// Place this in lib/types.ts or types/index.ts

export type JobStatus =
  | "unassigned"
  | "scheduled"
  | "dispatched"
  | "in-progress"
  | "completed"
  | "cancelled"
  | "on-hold";

export type JobPriority = "low" | "medium" | "high" | "urgent";

export type JobType = "hvac" | "plumbing" | "electrical" | "general" | "maintenance" | "repair" | "installation";

export type TechnicianStatus = "available" | "busy" | "offline" | "on-break";

export type MessageType = "status-update" | "message" | "notification";

export type MessageSenderType = "technician" | "dispatcher" | "customer" | "system";

export type EstimateStatus = "draft" | "sent" | "accepted" | "rejected" | "expired";

export type InvoiceStatus = "draft" | "sent" | "paid" | "overdue" | "cancelled";

export type LineItemType = "labor" | "part" | "material" | "service";

export interface Location {
  lat: number;
  lng: number;
}

export interface Address {
  street: string;
  city: string;
  state: string;
  zipCode: string;
  fullAddress: string;
  location?: Location;
}

export interface Customer {
  id: string;
  name: string;
  email: string;
  phone: string;
  address: Address;
  preferredContactMethod?: "email" | "phone" | "sms";
  notes?: string;
  createdAt: Date;
  updatedAt: Date;
}

export interface Technician {
  id: string;
  name: string;
  email: string;
  phone: string;
  avatar?: string;
  status: TechnicianStatus;
  currentLocation?: {
    lat: number;
    lng: number;
    lastUpdated: Date;
  };
  skills: JobType[];
  rating?: number;
  totalJobsCompleted: number;
  hireDate?: Date;
  certifications?: string[];
  vehicleInfo?: {
    make: string;
    model: string;
    licensePlate: string;
  };
  availability?: {
    [key: string]: {
      start: string;
      end: string;
      available: boolean;
    };
  };
  performance?: {
    totalJobs: number;
    completedJobs: number;
    onTimeRate: number;
    averageRating: number;
    customerSatisfaction: number;
  };
}

export interface Job {
  id: string;
  customerId: string;
  customerName: string;
  customerPhone: string;
  customerEmail: string;
  address: Address;
  jobType: JobType;
  priority: JobPriority;
  status: JobStatus;
  scheduledStart: Date;
  scheduledEnd: Date;
  estimatedDuration: number; // minutes
  actualDuration?: number; // minutes
  description: string;
  assignedTechnicianId?: string;
  assignedTechnicianName?: string;
  createdAt: Date;
  updatedAt: Date;
  completedAt?: Date;
  notes?: string;
  images?: string[]; // URLs to job photos
}

export interface LineItem {
  id: string;
  description: string;
  quantity: number;
  unitPrice: number;
  total: number;
  type: LineItemType;
}

export interface Estimate {
  id: string;
  jobId: string;
  customerId: string;
  lineItems: LineItem[];
  subtotal: number;
  tax: number;
  discount: number;
  total: number;
  status: EstimateStatus;
  expiresAt?: Date;
  createdAt: Date;
  updatedAt: Date;
  notes?: string;
}

export interface Invoice extends Estimate {
  invoiceNumber: string;
  status: InvoiceStatus;
  dueDate: Date;
  paidDate?: Date;
  paymentMethod?: string;
  paymentReference?: string;
  lateFee?: number;
}

export interface Message {
  id: string;
  jobId: string;
  senderId: string;
  senderType: MessageSenderType;
  senderName?: string;
  recipientId?: string;
  recipientType?: MessageSenderType;
  recipientName?: string;
  content: string;
  type: MessageType;
  status: "sent" | "delivered" | "read";
  createdAt: Date;
  attachments?: string[];
}

export interface JobConflict {
  jobId: string;
  conflictType: "overlap" | "travel-time" | "technician-unavailable";
  message: string;
}

export interface RescheduleRequest {
  jobId: string;
  newScheduledStart: Date;
  newScheduledEnd: Date;
  newTechnicianId?: string;
  reason?: string;
}

export interface DispatchBoardFilters {
  date?: Date;
  technicianId?: string;
  jobType?: JobType;
  status?: JobStatus;
  priority?: JobPriority;
  searchQuery?: string;
}

export interface MapBounds {
  north: number;
  south: number;
  east: number;
  west: number;
}

