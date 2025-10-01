import { request } from './http';

export interface CreateJobPayload {
  title: string;
  company: string;
  location: string;
  jobType: string;
  description: string;
  salary: number;
}

export interface Job extends CreateJobPayload {
  id: number;
  employerId: number;
  createdAt: string;
}

export interface ApplyPayload {
  coverLetter: string;
  cvUrl: string;
}

export interface ApplicationRow {
  id: number;
  fullName: string;
  email: string;
  cvUrl: string | null;
  coverLetter: string | null;
  createdAt: string;
}

export function listJobs() {
  return request<Job[]>('/api/jobs', { method: 'GET' });
}
export function getJob(id: number) {
  return request<Job>(`/api/jobs/${id}`, { method: 'GET' });
}
export function createJob(payload: CreateJobPayload) {
  return request<Job>('/api/jobs', {
    method: 'POST',
    body: JSON.stringify(payload),
  });
}

export function applyJob(jobId: number, payload: ApplyPayload) {
  return request<unknown>(`/api/jobs/${jobId}/apply`, {
    method: 'POST',
    body: JSON.stringify(payload),
  });
}
export function listApplications(jobId: number) {
  return request<ApplicationRow[]>(`/api/jobs/${jobId}/applications`, {
    method: 'GET',
  });
}
