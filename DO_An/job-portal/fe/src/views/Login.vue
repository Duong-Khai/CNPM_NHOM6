<script setup lang="ts">
import { ref } from 'vue'
import { useRoute, useRouter } from 'vue-router'
import { useAuth } from '@/stores/auth'

const router = useRouter()
const route = useRoute()
const { doLogin } = useAuth()

const email = ref('')
const password = ref('')
const loading = ref(false)
const err = ref<string | null>(null)

async function onSubmit() {
  if (loading.value) return
  err.value = null
  loading.value = true
  try {
    await doLogin(email.value.trim(), password.value)
    const redirect = (route.query.redirect as string) || '/'
    router.replace(redirect)
  } catch (e: any) {
    err.value = e?.message || 'Đăng nhập thất bại'
  } finally {
    loading.value = false
  }
}
</script>

<template>
  <div class="container" style="max-width:560px;margin:36px auto">
    <h2 style="text-align:center;margin-bottom:16px">Đăng nhập</h2>

    <form class="card form-compact" style="padding:16px" @submit.prevent="onSubmit">
      <label>Email
        <input
          v-model="email"
          class="input"
          type="email"
          autocomplete="email"
          placeholder="you@example.com"
          required
        />
      </label>

      <label>Mật khẩu
        <input
          v-model="password"
          class="input"
          type="password"
          autocomplete="current-password"
          placeholder="••••••"
          minlength="6"
          required
        />
      </label>

      <button class="btn-primary" :disabled="loading" style="margin-top:8px">
        {{ loading ? 'Đang đăng nhập...' : 'Đăng nhập' }}
      </button>

      <p v-if="err" style="color:#dc2626;margin:10px 0 0">{{ err }}</p>

      <p style="margin:12px 0 0;color:#6b7280">
        Chưa có tài khoản?
        <router-link to="/register">Đăng ký</router-link>
      </p>
    </form>
  </div>
</template>
<style scoped>

.card.form-compact {
  max-width: 520px;
  margin: 0 auto;
}

.form-compact label{
  display: flex;
  flex-direction: column;
  gap: 6px;           
  margin-bottom: 10px; 
}

.input{
  width: 100%;
  height: 40px;
  padding: 8px 12px;
  border: 1px solid #e5e7eb;
  border-radius: 8px;
  outline: none;
  box-sizing: border-box;
}

.btn-primary{
  width: 100%;
  height: 40px;
  border-radius: 8px;
}
</style>