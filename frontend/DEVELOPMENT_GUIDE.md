# Job Scheduler Development Guide

## Project Overview
A field service management application inspired by ServiceTitan, built with Next.js 16, shadcn/ui, and TailwindCSS. This guide outlines the architecture, features, and implementation approach for each module.

---

## Project Structure

```
jobscheduler/
├── app/
│   ├── (dashboard)/
│   │   ├── layout.tsx              # Dashboard layout with sidebar
│   │   ├── page.tsx                 # Dashboard home
│   │   ├── dispatch/
│   │   │   ├── page.tsx             # Dispatch Board main view
│   │   │   └── [jobId]/
│   │   │       └── page.tsx         # Job details page
│   │   ├── jobs/
│   │   │   ├── create/
│   │   │   │   └── page.tsx         # Book Job form
│   │   │   └── [jobId]/
│   │   │       └── page.tsx         # Job details & rescheduling
│   │   ├── technicians/
│   │   │   ├── page.tsx             # Technicians list
│   │   │   └── [technicianId]/
│   │   │       └── page.tsx         # Technician profile page
│   │   ├── customers/
│   │   │   ├── page.tsx             # Customers list
│   │   │   └── [customerId]/
│   │   │       └── page.tsx         # Customer page (accessible by tech)
│   │   ├── messages/
│   │   │   └── page.tsx             # Dispatch messages center
│   │   └── invoices/
│   │       ├── page.tsx             # Invoices list
│   │       ├── create/
│   │       │   └── page.tsx         # Create invoice/estimate
│   │       └── [invoiceId]/
│   │           └── page.tsx         # Invoice details
│   ├── api/
│   │   ├── jobs/
│   │   │   ├── route.ts             # GET, POST jobs
│   │   │   └── [jobId]/
│   │   │       └── route.ts         # GET, PUT, DELETE job
│   │   ├── technicians/
│   │   │   ├── route.ts             # GET technicians
│   │   │   └── [technicianId]/
│   │   │       └── route.ts         # GET, PUT technician
│   │   ├── customers/
│   │   │   ├── route.ts             # GET customers
│   │   │   └── [customerId]/
│   │   │       └── route.ts         # GET, PUT customer
│   │   ├── messages/
│   │   │   └── route.ts             # GET, POST messages
│   │   └── invoices/
│   │       ├── route.ts             # GET, POST invoices
│   │       └── [invoiceId]/
│   │           └── route.ts         # GET, PUT invoice
│   └── globals.css
├── components/
│   ├── ui/                          # shadcn components (you'll add these)
│   ├── dispatch/
│   │   ├── DispatchBoard.tsx        # Main dispatch board component
│   │   ├── TimelineView.tsx         # Timeline/grid view
│   │   ├── ListView.tsx             # List view of jobs
│   │   ├── JobCard.tsx              # Individual job card
│   │   ├── TechnicianColumn.tsx     # Technician list column
│   │   └── MapView.tsx              # Map with technician locations
│   ├── jobs/
│   │   ├── JobForm.tsx              # Book Job form
│   │   ├── JobDetails.tsx           # Job details view
│   │   └── RescheduleDialog.tsx     # Rescheduling interface
│   ├── technicians/
│   │   ├── TechnicianCard.tsx       # Technician card
│   │   └── TechnicianProfile.tsx    # Full technician profile
│   ├── customers/
│   │   ├── CustomerCard.tsx         # Customer card
│   │   └── CustomerProfile.tsx      # Customer profile page
│   ├── messages/
│   │   ├── MessagePanel.tsx         # Messages sidebar/panel
│   │   ├── MessageList.tsx          # List of messages
│   │   └── MessageItem.tsx          # Individual message
│   ├── invoices/
│   │   ├── InvoiceForm.tsx          # Invoice/Estimate form
│   │   └── InvoiceView.tsx          # Invoice display
│   └── layout/
│       ├── Sidebar.tsx               # Main navigation sidebar
│       ├── Header.tsx                # Top header bar
│       └── DashboardLayout.tsx       # Dashboard wrapper
├── lib/
│   ├── utils.ts                     # Already exists
│   ├── types.ts                     # TypeScript types/interfaces
│   ├── constants.ts                 # App constants
│   └── db.ts                        # Database/client setup
├── hooks/
│   ├── useJobs.ts                   # Jobs data hook
│   ├── useTechnicians.ts            # Technicians data hook
│   ├── useMessages.ts                # Messages data hook
│   └── useMap.ts                    # Map integration hook
└── types/
    └── index.ts                     # Shared TypeScript types
```

---

## Feature Breakdown

### 1. Book Job

**Purpose**: Allow dispatchers/admins to create new service jobs.

**Key Features**:
- Form with customer details (name, phone, email, address)
- Job type selection (e.g., HVAC, Plumbing, Electrical)
- Priority level (Low, Medium, High, Urgent)
- Preferred date/time selection
- Job description/notes
- Estimated duration
- Initial status (Scheduled, Unassigned)

**UI Components Needed**:
- Form with validation
- Date/Time picker
- Select dropdowns
- Text areas
- Address autocomplete (optional)

**Data Structure**:
```typescript
interface Job {
  id: string;
  customerId: string;
  customerName: string;
  customerPhone: string;
  customerEmail: string;
  address: string;
  jobType: string;
  priority: 'low' | 'medium' | 'high' | 'urgent';
  status: 'unassigned' | 'scheduled' | 'dispatched' | 'in-progress' | 'completed' | 'cancelled' | 'on-hold';
  scheduledStart: Date;
  scheduledEnd: Date;
  estimatedDuration: number; // minutes
  description: string;
  assignedTechnicianId?: string;
  createdAt: Date;
  updatedAt: Date;
  location: {
    lat: number;
    lng: number;
  };
}
```

---

### 2. Dispatch Board - Scheduling & Rescheduling

**Purpose**: Visual interface for managing technician schedules and job assignments.

#### 2a. Timeline/Grid View

**Key Features**:
- Horizontal timeline (hourly slots, e.g., 8 AM - 8 PM)
- Vertical list of technicians
- Drag-and-drop job cards between technicians and time slots
- Color-coded job status
- Visual duration representation (bar length = job duration)
- Click job card to view/edit details
- Filter by date, technician, job type, status
- Search functionality

**Visual Design**:
- Left column: Technician list with avatars, names, status indicators
- Main grid: Time slots as columns, technicians as rows
- Job cards: Colored bars spanning time slots with customer name, address, job type icon
- Status colors:
  - Green: Completed
  - Blue: Scheduled/Dispatched
  - Yellow: In Progress
  - Red: Urgent/Overdue
  - Gray: Cancelled/On Hold
  - Purple: Rescheduled

**Interaction**:
- Drag job card to reschedule
- Drag job card to different technician to reassign
- Click job card to open details modal/sheet
- Hover to show tooltip with job details
- Double-click to edit

#### 2b. Map View

**Key Features**:
- Interactive map (Leaflet or Google Maps)
- Display all active jobs as markers
- Display technician current locations (if available via GPS)
- Color-coded markers by status
- Cluster markers when zoomed out
- Click marker to view job details
- Route optimization visualization
- Filter by technician, job type, status

**Map Markers**:
- Job locations: Pins with job type icons
- Technician locations: Person icons with name
- Different colors for different statuses
- Info windows on click

#### 2c. List View

**Key Features**:
- Table/grid layout of all jobs
- Sortable columns (Date, Customer, Technician, Status, Priority)
- Filterable by status, technician, date range, job type
- Quick actions (Assign, Reschedule, View Details, Cancel)
- Bulk actions (Select multiple jobs)
- Pagination or infinite scroll

**Columns**:
- Status badge
- Customer name
- Address
- Job type
- Assigned technician
- Scheduled time
- Priority
- Actions (dropdown menu)

**Data Structure**:
```typescript
interface Technician {
  id: string;
  name: string;
  email: string;
  phone: string;
  avatar?: string;
  status: 'available' | 'busy' | 'offline' | 'on-break';
  currentLocation?: {
    lat: number;
    lng: number;
    lastUpdated: Date;
  };
  skills: string[]; // Job types they can handle
  rating?: number;
  totalJobsCompleted: number;
}
```

---

### 3. Rescheduling

**Purpose**: Easy rescheduling of jobs with conflict detection.

**Key Features**:
- Drag-and-drop on timeline
- Reschedule dialog with:
  - Date picker
  - Time picker
  - Technician selector
  - Conflict detection (show overlapping jobs)
  - Reason field (optional)
- Bulk rescheduling
- Auto-suggest optimal times based on technician availability
- Send notification to technician and customer

**Conflict Detection**:
- Check technician availability
- Check for overlapping jobs
- Check travel time between jobs
- Warn if rescheduling creates conflicts

---

### 4. Dispatch Message between Technician and Customer

**Purpose**: Real-time communication channel for job updates.

**Key Features**:
- Message panel/sidebar showing recent messages
- Filter by job, technician, customer
- Message types:
  - Status updates (auto-generated)
  - Manual messages
  - Customer inquiries
  - Technician responses
- Timestamps
- Read/unread indicators
- Search messages
- Send new message
- Attach files/images (optional)

**Message Panel UI**:
- List of messages grouped by job or chronologically
- Each message shows: sender, timestamp, content, associated job
- Click message to view job details
- Quick reply functionality

**Data Structure**:
```typescript
interface Message {
  id: string;
  jobId: string;
  senderId: string;
  senderType: 'technician' | 'dispatcher' | 'customer' | 'system';
  recipientId?: string;
  recipientType?: 'technician' | 'dispatcher' | 'customer';
  content: string;
  type: 'status-update' | 'message' | 'notification';
  status: 'sent' | 'delivered' | 'read';
  createdAt: Date;
  attachments?: string[];
}
```

---

### 5. Customer's Page Access by Technician

**Purpose**: Allow technicians to view customer information and history.

**Key Features**:
- Customer profile information:
  - Name, contact details, address
  - Service history (all past jobs)
  - Preferred contact method
  - Notes/special instructions
  - Payment history
  - Equipment/service history
- Current job details
- Ability to update job status
- Send message to customer
- View/update customer notes
- Access to customer's invoices

**Page Layout**:
- Header with customer name and contact info
- Tabs: Overview, Jobs History, Invoices, Notes, Equipment
- Quick actions: Call, Message, View Map

---

### 6. Technician's Access to Customer Page

**Purpose**: Same as above, but accessed from technician's perspective.

**Additional Features**:
- Mobile-optimized view
- Quick status update buttons
- Photo upload for job completion
- Signature capture (for completion)
- Offline mode support (optional)

---

### 7. Serviceman (Technician) Page

**Purpose**: Profile and dashboard for individual technicians.

**Key Features**:
- Technician profile:
  - Personal information
  - Skills/certifications
  - Performance metrics (jobs completed, rating, on-time rate)
  - Availability calendar
- Today's schedule
- Assigned jobs list
- Job history
- Earnings/reports (if applicable)
- Settings (notifications, preferences)

**Dashboard View**:
- Today's jobs count
- Upcoming jobs (next 3-5)
- Performance stats
- Quick actions (Start job, Update status, Message dispatcher)

**Data Structure**:
```typescript
interface TechnicianProfile extends Technician {
  hireDate: Date;
  certifications: string[];
  vehicleInfo?: {
    make: string;
    model: string;
    licensePlate: string;
  };
  availability: {
    monday: { start: string; end: string; available: boolean };
    tuesday: { start: string; end: string; available: boolean };
    // ... other days
  };
  performance: {
    totalJobs: number;
    completedJobs: number;
    onTimeRate: number;
    averageRating: number;
    customerSatisfaction: number;
  };
}
```

---

### 8. Estimation & Invoice

**Purpose**: Create estimates and convert them to invoices.

**Key Features**:

#### Estimation:
- Create estimate from job
- Line items:
  - Service items (labor, parts, materials)
  - Description, quantity, unit price, total
- Add/remove line items
- Discounts/coupons
- Tax calculation
- Total amount
- Expiration date
- Send to customer
- Convert to invoice

#### Invoice:
- Convert estimate to invoice
- Mark as paid/unpaid
- Payment method tracking
- Due date
- Late fee calculation
- PDF generation
- Email to customer
- Payment history

**Invoice Form**:
- Customer selection
- Job association
- Line items table
- Subtotal, tax, discount, total
- Payment terms
- Notes

**Data Structure**:
```typescript
interface LineItem {
  id: string;
  description: string;
  quantity: number;
  unitPrice: number;
  total: number;
  type: 'labor' | 'part' | 'material' | 'service';
}

interface Estimate {
  id: string;
  jobId: string;
  customerId: string;
  lineItems: LineItem[];
  subtotal: number;
  tax: number;
  discount: number;
  total: number;
  status: 'draft' | 'sent' | 'accepted' | 'rejected' | 'expired';
  expiresAt?: Date;
  createdAt: Date;
  notes?: string;
}

interface Invoice extends Estimate {
  invoiceNumber: string;
  status: 'draft' | 'sent' | 'paid' | 'overdue' | 'cancelled';
  dueDate: Date;
  paidDate?: Date;
  paymentMethod?: string;
  paymentReference?: string;
}
```

---

## Required shadcn/ui Components

### Core Components
1. **Button** - Primary actions, status filters, navigation
2. **Card** - Job cards, customer cards, technician cards, dashboard widgets
3. **Input** - Form inputs, search bars
4. **Label** - Form labels
5. **Textarea** - Job descriptions, notes, messages
6. **Select** - Dropdowns (job type, priority, technician, status)
7. **Checkbox** - Bulk selection, filters, preferences
8. **Radio Group** - Single choice selections
9. **Switch** - Toggle settings, availability
10. **Badge** - Status indicators, job types, priority levels
11. **Avatar** - Technician photos, customer avatars
12. **Separator** - Visual dividers
13. **Skeleton** - Loading states

### Layout Components
14. **Tabs** - Customer page tabs, dispatch board views
15. **Dialog** - Job details, reschedule dialog, confirmations
16. **Sheet** - Side panels (messages, job details)
17. **Dropdown Menu** - Actions menu, filters, user menu
18. **Popover** - Quick info, date pickers
19. **Tooltip** - Hover information
20. **Scroll Area** - Scrollable lists (technicians, messages, jobs)
21. **Resizable Panel Group** - Split views (timeline + map, list + details)

### Data Display
22. **Table** - Jobs list, invoices list, customer history
23. **Calendar** - Date selection, availability calendar
24. **Accordion** - Collapsible sections (job details, customer history)

### Form Components
25. **Form** - Form wrapper with validation
26. **Date Picker** - Schedule dates, due dates
27. **Time Picker** - Schedule times (may need custom or third-party)

### Feedback
28. **Alert** - Notifications, warnings, errors
29. **Toast** - Success/error messages (via sonner or similar)
30. **Progress** - Job progress, loading indicators

### Navigation
31. **Breadcrumb** - Navigation path
32. **Navigation Menu** - Main navigation (if not using custom)

### Additional (Optional but Recommended)
33. **Command** - Command palette for quick actions
34. **Context Menu** - Right-click actions on job cards
35. **Hover Card** - Quick preview on hover
36. **Menubar** - Top navigation bar
37. **Slider** - Filters, rating inputs

---

## Additional Dependencies Needed

### Map Integration
- `leaflet` + `react-leaflet` OR `@react-google-maps/api`
- `leaflet` types: `@types/leaflet`

### Drag and Drop
- `@dnd-kit/core` + `@dnd-kit/sortable` + `@dnd-kit/utilities` (recommended)
- OR `react-beautiful-dnd` (alternative)

### Date/Time Handling
- `date-fns` OR `dayjs` (date manipulation)
- `react-day-picker` (date picker component)

### Forms & Validation
- `react-hook-form` (form management)
- `zod` (schema validation)

### State Management (Optional)
- `zustand` OR `jotai` (lightweight state management)
- OR use React Server Components + Server Actions (Next.js 16)

### Real-time Updates (Optional)
- `socket.io-client` (for real-time messages/updates)
- OR use Next.js Server-Sent Events

### PDF Generation (Optional)
- `react-pdf` OR `jspdf` (for invoice PDFs)

### Icons
- `lucide-react` (already installed)

---

## Implementation Priority

### Phase 1: Core Foundation
1. Set up project structure
2. Create types/interfaces
3. Set up API routes structure
4. Create basic layout components (Sidebar, Header)
5. Implement Book Job form

### Phase 2: Dispatch Board
1. Create Dispatch Board layout
2. Implement List View
3. Add filtering and search
4. Implement Timeline View
5. Add drag-and-drop rescheduling

### Phase 3: Map Integration
1. Set up map component
2. Display job locations
3. Display technician locations (if available)
4. Add markers and info windows

### Phase 4: Messaging
1. Create message panel
2. Implement message list
3. Add send message functionality
4. Integrate with job status updates

### Phase 5: Customer & Technician Pages
1. Create customer profile page
2. Create technician profile page
3. Add job history views
4. Implement access controls

### Phase 6: Invoicing
1. Create estimate form
2. Create invoice form
3. Implement conversion (estimate → invoice)
4. Add invoice list and details

### Phase 7: Polish & Optimization
1. Add loading states
2. Error handling
3. Responsive design
4. Performance optimization
5. Testing

---

## Design Guidelines

### Color Scheme
- **Status Colors**:
  - Green: Completed/Success
  - Blue: Scheduled/Info
  - Yellow: In Progress/Warning
  - Red: Urgent/Error
  - Gray: Cancelled/Neutral
  - Purple: Rescheduled/Special

### Typography
- Use system fonts or Geist (already configured)
- Headings: Bold, clear hierarchy
- Body: Readable, appropriate line height

### Spacing
- Consistent padding/margins using Tailwind spacing scale
- Card spacing: `p-4` or `p-6`
- Section spacing: `mb-6` or `mb-8`

### Responsive Design
- Mobile-first approach
- Breakpoints: sm (640px), md (768px), lg (1024px), xl (1280px)
- Dispatch board: Stack on mobile, side-by-side on desktop
- Map: Full width on mobile, side panel on desktop

---

## Next Steps

1. **Install shadcn components** (use the list above)
2. **Set up database** (choose: JSON file for dev, Postgres for production)
3. **Create type definitions** (`lib/types.ts`)
4. **Build layout components** (Sidebar, Header)
5. **Start with Book Job** (simplest feature)
6. **Build Dispatch Board List View** (foundation for other views)
7. **Add Timeline View** (more complex)
8. **Integrate map** (external dependency)
9. **Add remaining features** (messages, profiles, invoices)

---

## Notes

- Use Next.js Server Components where possible for better performance
- Use Server Actions for mutations (Next.js 16 feature)
- Implement proper error boundaries
- Add loading.tsx and error.tsx files for each route
- Consider authentication/authorization (not covered in this guide)
- Add proper TypeScript types throughout
- Use Tailwind's utility classes for styling
- Keep components small and reusable
- Follow shadcn/ui patterns for component composition

