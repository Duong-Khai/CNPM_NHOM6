const BASE_URL = import.meta.env.VITE_API_URL as string;

const TOKEN_KEY = 'token';
export function setToken(token: string | null) {
  if (token) localStorage.setItem(TOKEN_KEY, token);
  else localStorage.removeItem(TOKEN_KEY);
}
export function getToken(): string | null {
  return localStorage.getItem(TOKEN_KEY);
}

export async function request<T>(path: string, options: RequestInit = {}): Promise<T> {
  const headers = new Headers(options.headers || {});
headers.set('Content-Type', 'application/json; charset=utf-8');

  const token = getToken();
  if (token) headers.set('Authorization', `Bearer ${token}`);

  const res = await fetch(`${BASE_URL}${path}`, { ...options, headers, mode: 'cors' });

  if (!res.ok) {
    const text = await res.text().catch(() => '');
    throw new Error(text || `HTTP ${res.status}`);
  }

  if (res.status === 204) return undefined as T;

  const text = await res.text();
  if (!text) return undefined as T; 

  const ct = res.headers.get('content-type') || '';
  if (ct.includes('application/json')) {
    return JSON.parse(text) as T;
  }
  return text as unknown as T;
}
