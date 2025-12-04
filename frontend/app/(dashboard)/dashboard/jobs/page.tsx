"use client";

import { useState, useEffect } from "react";
import Link from "next/link";
import { Plus, Search, Filter, Link2 } from "lucide-react";

type TabType = "all" | "current" | "completed" | "inactive";

export default function JobsPage() {
  const [selectedTab, setSelectedTab] = useState<TabType>("all");
  const [selectedJobs, setSelectedJobs] = useState<string[]>([]);
  const [jobsData, setJobsData] = useState<any[]>([]);

  const [openModal, setOpenModal] = useState(false);
  const [serviceMen, setServiceMen] = useState<any[]>([]);
  const [selectedServiceMan, setSelectedServiceMan] = useState<string>("");
  const [assignJobId, setAssignJobId] = useState<string>("");

  // ---------------------------
  // GET ALL JOBS
  // ---------------------------
  const fetchJobs = async () => {
    try {
      const res = await fetch("http://192.168.1.2:8085/job-detail/get-all");
      const json = await res.json();
      setJobsData(json.data || []);
    } catch (err) {
      console.log("Error fetching jobs:", err);
    }
  };

  useEffect(() => {
    fetchJobs();
  }, []);

  // ---------------------------
  // FILTER JOBS
  // ---------------------------
  const getFilteredJobs = () => {
    switch (selectedTab) {
      case "current":
        return jobsData.filter(
          (job) =>
            job.status === "PENDING" ||
            job.status === "IN_PROGRESS" ||
            job.status === "SCHEDULED"
        );
      case "completed":
        return jobsData.filter((job) => job.status === "COMPLETED");
      case "inactive":
        return jobsData.filter((job) => !job.isActive);
      default:
        return jobsData;
    }
  };

  const jobs = getFilteredJobs();

  const handleSelectJob = (jobId: string) => {
    setSelectedJobs((prev) =>
      prev.includes(jobId)
        ? prev.filter((id) => id !== jobId)
        : [...prev, jobId]
    );
  };

  const handleSelectAll = () => {
    if (selectedJobs.length === jobs.length) {
      setSelectedJobs([]);
    } else {
      setSelectedJobs(jobs.map((job) => String(job.id)));
    }
  };

  // ---------------------------
  // OPEN ASSIGN MODAL
  // ---------------------------
  const openAssignModal = async (jobId: string) => {
    setAssignJobId(jobId);

    try {
      const res = await fetch("http://192.168.1.2:8085/service-man/all");
      const json = await res.json();
      setServiceMen(json.data || []);
    } catch (error) {
      console.log("Error fetching service men:", error);
    }

    setOpenModal(true);
  };

  // ---------------------------
  // ASSIGN SERVICE MAN
  // ---------------------------
  const assignServiceMan = async () => {
    if (!selectedServiceMan) {
      alert("Please select a service man!");
      return;
    }

    try {
      const url = `http://192.168.1.2:8085/service-man-job-detail/assign-job-detail?serviceManId=${selectedServiceMan}&jobDetailId=${assignJobId}`;

      const res = await fetch(url, { method: "PUT" });
      const json = await res.json();

      alert(json.message || "Assigned successfully!");

      setOpenModal(false);
      setSelectedServiceMan("");
      fetchJobs();
    } catch (error) {
      console.log("Error assigning:", error);
      alert("Failed to assign service man");
    }
  };

  return (
    <div className="space-y-6">
      {/* HEADER */}
      <div className="flex items-center gap-4">
        <div>
          <h1 className="text-3xl font-bold">Jobs</h1>
          <p className="text-muted-foreground">Manage all service jobs</p>
        </div>

        <div className="flex-1 flex gap-4">
          <div className="relative flex-1">
            <Search className="absolute left-3 top-1/2 h-4 w-4 -translate-y-1/2 text-muted-foreground" />
            <input
              type="search"
              placeholder="Search jobs..."
              className="w-full rounded-lg border pl-10 pr-4 py-2 text-sm"
            />
          </div>
          <button className="flex items-center gap-2 rounded-lg border px-4 py-2 text-sm font-medium">
            <Filter className="h-4 w-4" />
            Filter
          </button>
        </div>

        <div className="flex items-center gap-2">
          <Link
            href="/dashboard/jobs/create"
            className="flex items-center gap-2 rounded-lg bg-primary px-4 py-2 text-sm font-medium text-white"
          >
            <Plus className="h-4 w-4" />
            Add
          </Link>
        </div>
      </div>

      {/* TABS */}
      <div className="rounded-lg border">
        <div className="border-b">
          <div className="flex">
            {["all", "current", "completed", "inactive"].map((tab) => (
              <button
                key={tab}
                onClick={() => setSelectedTab(tab as TabType)}
                className={`px-6 py-3 text-sm font-medium ${
                  selectedTab === tab
                    ? "border-b-2 border-primary text-primary"
                    : "text-muted-foreground"
                }`}
              >
                {tab === "all"
                  ? "All Jobs"
                  : tab.charAt(0).toUpperCase() + tab.slice(1)}
              </button>
            ))}
          </div>
        </div>

        {/* TABLE */}
        <div className="overflow-x-auto">
          <table className="w-full">
            <thead className="border-b bg-muted/50">
              <tr>
                <th className="px-4 py-3">
                  <input
                    type="checkbox"
                    checked={selectedJobs.length === jobs.length && jobs.length > 0}
                    onChange={handleSelectAll}
                  />
                </th>

                <th className="px-6 py-3 text-left">Customer Name</th>
                <th className="px-6 py-3 text-left">Job Type</th>
                <th className="px-6 py-3 text-left">Technician</th>
                <th className="px-6 py-3 text-left">Scheduled Hours</th>
                <th className="px-6 py-3 text-left">Phone Number</th>
                <th className="px-6 py-3 text-left">Address</th>
                <th className="px-6 py-3 text-left">City</th>
                <th className="px-6 py-3 text-left">State</th>
                <th className="px-6 py-3 text-left">Zip Code</th>
                <th className="px-6 py-3 text-left">Expected Date</th>
                <th className="px-6 py-3 text-left">Completed</th>
                <th className="px-6 py-3 text-left">Active/Inactive</th>
                <th className="px-6 py-3 text-left">Assign</th>
              </tr>
            </thead>

            <tbody className="divide-y">
              {jobs.map((job) => (
                <tr key={job.id} className="hover:bg-accent">
                  <td className="px-4">
                    <input
                      type="checkbox"
                      checked={selectedJobs.includes(String(job.id))}
                      onChange={() => handleSelectJob(String(job.id))}
                    />
                  </td>

                  <td className="px-6 py-4 font-medium">
                    {job.customerName}
                  </td>

                  <td className="px-6 py-4">{job.jobTypeName}</td>

                  <td className="px-6 py-4">
                    {job.serviceName || "Not Assigned"}
                  </td>

                  <td className="px-6 py-4">{job.time}</td>

                  <td className="px-6 py-4">{job.customerPhone}</td>

                  <td className="px-6 py-4">{job.customerAddress}</td>

                  <td className="px-6 py-4 capitalize">{job.customerCity}</td>

                  <td className="px-6 py-4 uppercase">{job.customerState}</td>

                  <td className="px-6 py-4">{job.customerZip}</td>

                  <td className="px-6 py-4">{job.date}</td>

                  <td className="px-6 py-4">{job.completed ?? "NO"}</td>

                  <td className="px-6 py-4">
                    <span
                      className={`px-3 py-1 rounded-full text-xs ${
                        job.isActive
                          ? "bg-green-100 text-green-700"
                          : "bg-gray-200 text-gray-600"
                      }`}
                    >
                      {job.isActive ? "Active" : "Inactive"}
                    </span>
                  </td>

                  <td className="px-6 py-4">
                    <button
                      onClick={() => openAssignModal(String(job.id))}
                      className="text-purple-600 hover:text-purple-800"
                    >
                      <Link2 className="w-5 h-5" />
                    </button>
                  </td>
                </tr>
              ))}
            </tbody>
          </table>
        </div>
      </div>

      {/* ASSIGN MODAL */}
      {openModal && (
        <div className="fixed inset-0 bg-black/40 flex items-center justify-center">
          <div className="bg-white rounded-lg p-6 w-[400px] space-y-4">
            <h2 className="text-xl font-semibold">Assign Service Man</h2>

            <select
              className="w-full border rounded p-2"
              value={selectedServiceMan}
              onChange={(e) => setSelectedServiceMan(e.target.value)}
            >
              <option value="">Select Service Man</option>

              {serviceMen.map((s) => (
                <option key={s.id} value={s.id}>
                  {s.name}
                </option>
              ))}
            </select>

            <div className="flex justify-end gap-3">
              <button
                onClick={() => setOpenModal(false)}
                className="px-4 py-2 border rounded"
              >
                Cancel
              </button>

              <button
                onClick={assignServiceMan}
                className="px-4 py-2 bg-blue-600 text-white rounded"
              >
                Assign
              </button>
            </div>
          </div>
        </div>
      )}
    </div>
  );
}
