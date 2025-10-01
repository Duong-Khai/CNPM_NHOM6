<template>
  <div class="layout">
    <header class="header">
      <div class="container row">
        <div class="brand">
          <div class="logo">IT</div>
          <nav class="menu">
            <router-link to="/">Trang chủ</router-link>
          </nav>
        </div>

        <div class="actions">
          <div class="search">
            <input placeholder="Tìm kiếm việc làm..." />
            <button aria-label="Tìm">&#128269;</button>
          </div>

          <template v-if="!isLoggedIn">
            <router-link to="/login" class="btn ghost">Đăng nhập</router-link>
            <router-link to="/register" class="btn primary">Đăng ký</router-link>
            <router-link to="/jobs/new" class="btn info">Đăng tuyển & tìm hồ sơ</router-link>
          </template>

          <template v-else>
            <span class="user-chip">
              Xin chào, <strong>{{ user?.fullName }}</strong>
              <small> ({{ user?.role === 'EMPLOYER' ? 'Nhà tuyển dụng' : 'Ứng viên' }})</small>
            </span>
            <router-link v-if="user?.role === 'EMPLOYER'" to="/jobs/new" class="btn info">
              Đăng tuyển & tìm hồ sơ
            </router-link>
            <button class="btn ghost" @click="doLogout">Đăng xuất</button>
          </template>
        </div>
      </div>
    </header>

    <section class="hero">
      <div class="inner">
        <router-view :key="$route.fullPath" />
      </div>
    </section>

    <FloatingHelp
      :favorites="favCount"
      @click-fav="onFav"
      @click-shield="onShield"
      @click-feedback="onFeedback"
      @click-support="onSupport"
    />

    <footer class="container site-footer" style="padding:28px 16px">
      <div style="display:grid;gap:24px;grid-template-columns:1.2fr 1fr 1fr 1fr">
        <div>
          <div style="font-weight:700;margin-bottom:8px">Liên hệ</div>
          <p>Hotline: (024) 1234 5678<br/>Giờ hành chính</p>
          <p>Email: hotro@email.com</p>
        </div>
        <div>
          <h4>Liên hệ</h4>
          <ul>
            <li><a href="#">Giới thiệu</a></li><li><a href="#">Tuyển dụng</a></li>
            <li><a href="#">Liên hệ</a></li><li><a href="#">Chính sách bảo mật</a></li>
            <li><a href="#">Điều khoản dịch vụ</a></li>
          </ul>
        </div>
        <div>
          <h4>Đối tác</h4>
          <ul>
            <li><a href="#">TestCenter</a></li><li><a href="#">TopHR</a></li>
            <li><a href="#">TopCV</a></li><li><a href="#">Happy Time</a></li>
          </ul>
        </div>
        <div>
          <h4>Xây dựng sự nghiệp</h4>
          <ul>
            <li><a href="#">Việc làm tốt nhất</a></li><li><a href="#">Việc làm lương cao</a></li>
            <li><a href="#">Việc làm IT</a></li><li><a href="#">Việc làm Senior</a></li>
          </ul>
        </div>
      </div>
    </footer>
  </div>
</template>

<script setup lang="ts">
import { computed, ref } from 'vue'
import { useRouter } from 'vue-router'
import { useAuth } from '@/stores/auth'
import FloatingHelp from '@/components/FloatingHelp.vue'

const router = useRouter()
const { state, isLoggedIn, logout } = useAuth()
const user = computed(() => state.user)

const favCount = ref(0)

function doLogout() {
  logout()
  router.push({ name: 'home' })
}

function onFav(){ favCount.value++ }
function onShield(){ alert('Thông tin an toàn / chính sách bảo mật') }
function onFeedback(){ alert('Góp ý: mở form góp ý tại đây') }
function onSupport(){ alert('Hỗ trợ: mở chat / đường dây nóng') }
</script>

<style>
html, body, #app { height: 100%; }
</style>

<style scoped>
.layout{
  min-height: 100vh;
  display: flex;
  flex-direction: column;
}

.hero{
  flex: 1;
  display: flex;
}
.hero .inner{ flex: 1; }

.site-footer{ margin-top: auto; }

.header .row{ display:flex; align-items:center; }
.actions{ margin-left:auto; display:flex; align-items:center; gap:10px; flex-wrap:nowrap; }
.search{ display:flex; align-items:center; border:1px solid #e5e7eb; border-radius:20px; overflow:hidden; flex:0 1 320px; min-width:260px; }
.search input{ width:100%; min-width:0; padding:8px 12px; border:0; outline:0; }
.search button{ border:0; background:#f3f4f6; padding:8px 10px; cursor:pointer; }
.user-chip{ padding:6px 10px; border:1px solid #d1d5db; border-radius:999px; margin-right:8px; white-space:nowrap; }

@media (max-width: 1024px){
  .actions{ flex-wrap:wrap; justify-content:flex-end; }
  .search{ order:-1; flex:1 1 100%; margin-top:8px; }
}

:root{
  --header-h: 64px;       
}

.header{
  position: sticky;
  top: 0;
  z-index: 1000;
  background: #fff;
}

.hero{
  padding-top: 20px;       
}

</style>
