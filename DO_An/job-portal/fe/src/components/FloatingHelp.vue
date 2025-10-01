<script setup lang="ts">
defineProps<{
  favorites?: number        // số yêu thích để gắn badge
}>()

// emit các sự kiện để App hoặc trang hiện tại xử lý
const emit = defineEmits<{
  (e: 'click-fav'): void
  (e: 'click-shield'): void
  (e: 'click-feedback'): void
  (e: 'click-support'): void
}>()
</script>

<template>
  <div class="fab-stack">
    <!-- Nút trái tim có badge -->
    <button class="fab" title="Yêu thích" @click="emit('click-fav')">
      <svg viewBox="0 0 24 24" class="ico"><path
        d="M12.1 21.35l-1.1-.99C5.14 15.36 2 12.5 2 8.99 2 6.24 4.24 4 6.99 4c1.58 0 3.09.74 4.06 1.9A5.25 5.25 0 0 1 15.1 4C17.86 4 20.1 6.24 20.1 8.99c0 3.51-3.14 6.37-8 11.37l-.99.99z"
        fill="currentColor"/></svg>
      <span v-if="(favorites ?? 0) >= 0" class="badge">{{ favorites ?? 0 }}</span>
    </button>

    <!-- Nút “an toàn” -->
    <button class="fab" title="An toàn" @click="emit('click-shield')">
      <svg viewBox="0 0 24 24" class="ico"><path
        d="M12 2l7 3v6c0 5-3.5 9.7-7 11-3.5-1.3-7-6-7-11V5l7-3z"
        fill="currentColor"/></svg>
    </button>

    <!-- Panel gồm 2 mục: Góp ý + Hỗ trợ -->
    <div class="panel">
      <button class="panel-item" @click="emit('click-feedback')">
        <svg viewBox="0 0 24 24" class="ico"><path
          d="M2 4h20v12H6l-4 4V4z" fill="currentColor"/></svg>
      </button>
      <button class="panel-item" @click="emit('click-support')">
        <svg viewBox="0 0 24 24" class="ico"><path
          d="M12 1a9 9 0 0 0-9 9v2a3 3 0 0 0 3 3h1v-6H6a6 6 0 0 1 12 0h-1v6h1a3 3 0 0 0 3-3v-2a9 9 0 0 0-9-9zm-2 18h4v3h-4z"
          fill="currentColor"/></svg>
      </button>
    </div>
  </div>
</template>

<style scoped>
.fab-stack{
  position: fixed;
  right: 10px;
  bottom: 22px;
  display: flex;
  flex-direction: column;
  gap: 12px;
  z-index: 1000;
}

/* Nút tròn */
.fab{
  position: relative;
  width: 46px; height: 46px;
  border-radius: 50%;
  background: #fff;
  color: #22c55e;               
  border: 1px solid #e5e7eb;
  box-shadow: 0 6px 14px rgba(0,0,0,.08);
  display: grid; place-items: center;
  cursor: pointer;
  transition: transform .12s ease, box-shadow .12s ease;
}
.fab:hover{ transform: translateY(-2px); box-shadow: 0 8px 18px rgba(0,0,0,.12); }

.badge{
  position: absolute;
  top: -6px; right: -6px;
  min-width: 20px; height: 20px;
  padding: 0 6px;
  border-radius: 999px;
  background: #22c55e;
  color: #fff;
  font-size: 12px;
  line-height: 20px;
  text-align: center;
  border: 2px solid #fff;
}

.ico{ width: 22px; height: 22px; }

/* Panel (viên trắng, nền highlight xanh nhạt mục trên) */
.panel{
  display: flex;
  flex-direction: column;
  border-radius: 12px;
  overflow: hidden;
  border: 1px solid #e5e7eb;
  background: #fff;
  box-shadow: 0 6px 14px rgba(0,0,0,.08);
}
.panel-item{
  display: flex; align-items: center; gap: 10px;
  padding: 10px 12px;   
  color: #16a34a;
  background: #eafaf0;         /* xanh nhạt */
  border: none; cursor: pointer;
  font-weight: 600;
}
.panel-item + .panel-item{
  background: #fff; color: #16a34a;
  border-top: 1px solid #f0f2f4;
}
.panel-item:hover{ filter: brightness(0.97); }
</style>
