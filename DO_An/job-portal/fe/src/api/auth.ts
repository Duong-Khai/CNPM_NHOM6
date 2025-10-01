import { request, setToken } from './http';

export type Role = 'EMPLOYER' | 'CANDIDATE';

export interface LoginResp {
  token?: string;
  userId?: number;
  fullName?: string;
  email?: string;
  role?: Role;
}

export async function register(payload: {
  fullName: string;
  email: string;
  password: string;
  role: Role;
}) {
  return request<unknown>('/api/auth/register', {
    method: 'POST',
    body: JSON.stringify(payload),
  });
}

export async function login(email: string, password: string) {
  const data = await request<LoginResp>('/api/auth/login', {
    method: 'POST',
    body: JSON.stringify({ email, password }),
  });
  if (data.token) setToken(data.token); 
  return data;
}

export function logout() {
  setToken(null);
}
