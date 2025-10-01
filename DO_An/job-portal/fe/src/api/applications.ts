import { request } from './http';

export interface ApplyPayload {
  coverLetter?: string;
  cvUrl?: string;
}

export interface Application {
  id: number;
  jobId: number;
  candidateId: number;
  candidateName?: string;
  candidateEmail?: string;
  coverLetter?: string;
  cvUrl?: string;
  createdAt: string;
}

// Candidate apply
export function applyToJob(jobId: number, payload: ApplyPayload) {
  return request<Application>(`/api/jobs/${jobId}/apply`, {
    method: 'POST',
    body: JSON.stringify(payload),
  });
}

// Employer xem danh sách ứng tuyển của 1 job
export function listApplications(jobId: number) {
  return request<Application[]>(`/api/jobs/${jobId}/applications`, {
    method: 'GET',
  });
}
