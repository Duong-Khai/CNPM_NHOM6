<script setup lang="ts">
import { ref } from 'vue'
import { useRouter } from 'vue-router'
import { useAuth, type Role } from '@/stores/auth'  // ← dùng store

const router = useRouter()
const auth = useAuth()

const fullName = ref('')
const email = ref('')
const password = ref('')
const role = ref<Role>('CANDIDATE')

const loading = ref(false)
const okMsg = ref<string | null>(null)
const errMsg = ref<string | null>(null)

async function onSubmit() {
  loading.value = true
  okMsg.value = null
  errMsg.value = null
  try {
    await auth.doRegister({
      fullName: fullName.value,
      email: email.value,
      password: password.value,
      role: role.value
    })
    okMsg.value = 'Đăng ký & đăng nhập thành công!'
    router.push({ name: 'home' }) // header sẽ đổi ngay vì store đã có user
  } catch (e: any) {
    errMsg.value = e.message || 'Đăng ký thất bại'
  } finally {
    loading.value = false
  }
}
</script>


<template>
  <div class="container" style="max-width:560px; margin:40px auto">
    <h2 style="text-align:center; margin-bottom:16px">Đăng ký tài khoản</h2>

    <form class="card form-compact" @submit.prevent="onSubmit" style="padding:16px">
      <div class="form-rows">
        <div class="field">
          <label for="fullName">Họ tên</label>
          <input id="fullName" v-model="fullName" class="input" type="text" required autocomplete="name" />
        </div>

        <div class="field">
          <label for="regEmail">Email</label>
          <input id="regEmail" v-model="email" class="input" type="email" required autocomplete="email" />
        </div>

        <div class="field">
          <label for="regPassword">Mật khẩu</label>
          <input id="regPassword" v-model="password" class="input" type="password" minlength="6" required autocomplete="new-password" />
        </div>

        <div class="field">
          <label for="role">Tư cách</label>
          <select id="role" v-model="role" class="select" required>
            <option value="CANDIDATE">Ứng viên</option>
            <option value="EMPLOYER">Nhà tuyển dụng</option>
          </select>
        </div>
      </div>

      <button class="btn-primary" :disabled="loading">
        {{ loading ? 'Đang đăng ký...' : 'Đăng ký' }}
      </button>

      <p v-if="okMsg" style="color:#16a34a; margin-top:8px">{{ okMsg }}</p>
      <p v-if="errMsg" style="color:#dc2626; margin-top:8px">{{ errMsg }}</p>
    </form>
  </div>
</template>

