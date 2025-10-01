import { reactive, computed } from 'vue';
import * as api from '@/api/auth';

export type Role = 'EMPLOYER' | 'CANDIDATE';
export type User = { userId:number; fullName:string; email:string; role:Role } | null;

const state = reactive<{ token: string; user: User }>({
  token: localStorage.getItem('token') || '',
  user: localStorage.getItem('user') ? JSON.parse(localStorage.getItem('user')!) : null,
});

function setAuth(token: string, user: NonNullable<User>) {
  state.token = token;
  state.user = user;
  localStorage.setItem('token', token);
  localStorage.setItem('user', JSON.stringify(user));
}

function clearAuth() {
  state.token = '';
  state.user = null;
  localStorage.removeItem('token');
  localStorage.removeItem('user');
}

export function useAuth() {
  const isLoggedIn = computed(() => !!state.token && !!state.user);

  async function doRegister(payload: {fullName:string; email:string; password:string; role:Role}) {
    return api.register(payload);
  }

  async function doLogin(email: string, password: string) {
    const data = await api.login(email, password) as any; 
    if (!data?.token) throw new Error('Server không trả token');
    setAuth(data.token as string, {
      userId: data.userId,
      fullName: data.fullName,
      email: data.email,
      role: data.role,
    });
  }

  function logout() {
    clearAuth();
  }

  return { state, isLoggedIn, doRegister, doLogin, logout };
}
