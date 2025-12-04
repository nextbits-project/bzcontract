"use client";

import { useState } from "react";
import { useRouter } from "next/navigation";
import { ArrowLeft } from "lucide-react";
import Link from "next/link";

export default function AddTechnicianPage() {
  const router = useRouter();

  const [formData, setFormData] = useState({
    id: 0,
    name: "",
    email: "",
    password: "",
    phone: "",
    technicianCode: "",
    specialization: "",
    skills: "",
    availabilityStatus: "available",
    currentLocation: "",
    rating: 0,
    experienceYears: 0,
    address: "",
    city: "",
    state: "",
    zipCode: "",
    assignedJobsCount: 0,
    completedJobsCount: 0,
    notes: "",
  });

  const [loading, setLoading] = useState(false);

  const handleChange = (e: any) => {
    setFormData({ ...formData, [e.target.name]: e.target.value });
  };

  const handleSubmit = async (e: any) => {
    e.preventDefault();
    setLoading(true);

    try {
      const res = await fetch("http://192.168.1.2:8085/service-man/save", {
        method: "POST",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify(formData),
      });

      if (!res.ok) {
        throw new Error("Failed to save technician");
      }

      alert("Technician added successfully!");
      router.push("/dashboard/technicians");
    } catch (err) {
      console.error(err);
      alert("Error saving technician");
    } finally {
      setLoading(false);
    }
  };

  return (
    <div className="space-y-6 max-w-3xl">
      {/* Back Button */}
      <Link
        href="/dashboard/technicians"
        className="inline-flex items-center text-sm text-muted-foreground hover:text-primary"
      >
        <ArrowLeft className="w-4 h-4 mr-1" />
        Back to Technicians
      </Link>

      <h1 className="text-3xl font-bold">Add Technician</h1>

      <form
        onSubmit={handleSubmit}
        className="rounded-lg border border-border bg-card p-6 space-y-4"
      >
        {/* Basic Details */}
        <div className="grid grid-cols-1 md:grid-cols-2 gap-4">
          <input
            name="name"
            placeholder="Full Name"
            className="input"
            onChange={handleChange}
            required
          />
          <input
            name="email"
            placeholder="Email"
            className="input"
            onChange={handleChange}
            required
          />
          <input
            name="password"
            type="password"
            placeholder="Password"
            className="input"
            onChange={handleChange}
            required
          />
          <input
            name="phone"
            placeholder="Phone Number"
            className="input"
            onChange={handleChange}
            required
          />
        </div>

        {/* Codes & Skills */}
        <div className="grid grid-cols-1 md:grid-cols-2 gap-4">
          <input
            name="technicianCode"
            placeholder="Technician Code"
            className="input"
            onChange={handleChange}
          />
          <input
            name="specialization"
            placeholder="Specialization"
            className="input"
            onChange={handleChange}
          />
          <input
            name="skills"
            placeholder="Skills (comma separated)"
            className="input"
            onChange={handleChange}
          />

          <select
            name="availabilityStatus"
            className="input"
            onChange={handleChange}
          >
            <option value="available">Available</option>
            <option value="busy">Busy</option>
            <option value="offline">Offline</option>
          </select>
        </div>

        {/* Address */}
        <textarea
          name="address"
          placeholder="Address"
          className="input h-20"
          onChange={handleChange}
        />

        <div className="grid grid-cols-1 md:grid-cols-3 gap-4">
          <input
            name="city"
            placeholder="City"
            className="input"
            onChange={handleChange}
          />
          <input
            name="state"
            placeholder="State"
            className="input"
            onChange={handleChange}
          />
          <input
            name="zipCode"
            placeholder="Zip Code"
            className="input"
            onChange={handleChange}
          />
        </div>

        {/* Other Fields */}
        <div className="grid grid-cols-1 md:grid-cols-2 gap-4">
          <input
            name="currentLocation"
            placeholder="Current Location"
            className="input"
            onChange={handleChange}
          />
          <input
            name="experienceYears"
            type="number"
            placeholder="Experience Years"
            className="input"
            onChange={handleChange}
          />
          <input
            name="rating"
            type="number"
            placeholder="Rating"
            className="input"
            onChange={handleChange}
          />
        </div>

        <textarea
          name="notes"
          placeholder="Notes"
          className="input h-20"
          onChange={handleChange}
        />

        <button
          type="submit"
          disabled={loading}
          className="rounded-lg bg-primary text-primary-foreground px-6 py-2 hover:bg-primary/90"
        >
          {loading ? "Saving..." : "Save Technician"}
        </button>
      </form>
    </div>
  );
}
