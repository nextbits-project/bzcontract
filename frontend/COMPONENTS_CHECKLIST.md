# shadcn/ui Components Checklist

## Required Components for Job Scheduler

### Core UI Components
- [ ] Button
- [ ] Card
- [ ] Input
- [ ] Label
- [ ] Textarea
- [ ] Select
- [ ] Checkbox
- [ ] Radio Group
- [ ] Switch
- [ ] Badge
- [ ] Avatar
- [ ] Separator
- [ ] Skeleton

### Layout & Navigation
- [ ] Tabs
- [ ] Dialog
- [ ] Sheet
- [ ] Dropdown Menu
- [ ] Popover
- [ ] Tooltip
- [ ] Scroll Area
- [ ] Resizable Panel Group

### Data Display
- [ ] Table
- [ ] Calendar
- [ ] Accordion

### Forms
- [ ] Form
- [ ] Date Picker (use with Calendar)

### Feedback
- [ ] Alert
- [ ] Toast (install `sonner` separately)

### Navigation
- [ ] Breadcrumb
- [ ] Navigation Menu (optional)

### Advanced (Optional)
- [ ] Command
- [ ] Context Menu
- [ ] Hover Card
- [ ] Menubar
- [ ] Slider

---

## Installation Commands

Run these commands to install shadcn components:

```bash
# Core components
npx shadcn@latest add button card input label textarea select checkbox radio-group switch badge avatar separator skeleton

# Layout components
npx shadcn@latest add tabs dialog sheet dropdown-menu popover tooltip scroll-area

# Data display
npx shadcn@latest add table calendar accordion

# Forms
npx shadcn@latest add form

# Feedback
npx shadcn@latest add alert
npm install sonner  # For toast notifications

# Navigation
npx shadcn@latest add breadcrumb

# Advanced (optional)
npx shadcn@latest add command context-menu hover-card menubar slider
```

---

## Additional Packages Needed

```bash
# Map integration
pnpm add leaflet react-leaflet @types/leaflet

# OR for Google Maps
pnpm add @react-google-maps/api

# Drag and drop
pnpm add @dnd-kit/core @dnd-kit/sortable @dnd-kit/utilities

# Date handling
pnpm add date-fns react-day-picker

# Forms & validation
pnpm add react-hook-form zod @hookform/resolvers

# State management (optional)
pnpm add zustand

# Real-time (optional)
pnpm add socket.io-client

# PDF generation (optional)
pnpm add react-pdf jspdf
```

