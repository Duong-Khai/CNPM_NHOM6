<script setup lang="ts">
import { onMounted, ref } from 'vue';
import { useRoute, useRouter } from 'vue-router';
import { getJob, type Job } from '@/api/jobs';
import { useAuth } from '@/stores/auth';

const route = useRoute();
const router = useRouter();
const { isLoggedIn } = useAuth();

const job = ref<Job | null>(null);
const loading = ref(true);
const error = ref<string | null>(null);

onMounted(async () => {
  try {
    const id = Number(route.params.id);
    job.value = await getJob(id);
  } catch (e: any) {
    error.value = e.message || 'Không tải được chi tiết công việc';
  } finally {
    loading.value = false;
  }
});

function apply() {
  if (!job.value) return;
  if (!isLoggedIn.value) {
    router.push({ name: 'login', query: { redirect: `/jobs/${job.value.id}/apply` } });
    return;
  }
  router.push({ name: 'apply', params: { id: job.value.id } });
}
</script>

<template>
  <div class="container" style="max-width:900px;margin:0 auto">
    <div v-if="loading">Đang tải...</div>
    <div v-else-if="error" style="color:#dc2626">{{ error }}</div>

    <article v-else class="job-detail card">
      <header class="header">
        <h1 class="title">{{ job!.title }}</h1>
        <div class="meta">
          <span class="company">{{ job!.company }}</span>
          <span class="dot">•</span>
          <span class="loc">{{ job!.location }}</span>
          <span class="dot" v-if="job!.jobType">•</span>
          <span class="type" v-if="job!.jobType">{{ job!.jobType }}</span>
        </div>
      </header>

      <section class="body">
        <h3>Mô tả công việc</h3>
        <p class="desc" style="white-space:pre-line">{{ job!.description }}</p>

        <div class="salary" v-if="job!.salary">
          <strong>Mức lương:</strong>
          {{ job!.salary.toLocaleString('vi-VN') }} đ
        </div>
      </section>

      <footer class="actions">
        <button class="btn primary" @click="apply">Ứng tuyển</button>
        <router-link class="btn ghost" :to="{ name: 'home' }">Quay lại</router-link>
      </footer>
    </article>
  </div>
</template>

<style scoped>
.job-detail{
  padding: 18px;
  border-radius: 14px;
  border: 2px solid #2563eb;
  background: #fff;
  box-shadow: 0 6px 18px rgba(0,0,0,.06);
}
.header .title{ margin:0 0 4px; font-size:28px; font-weight:800; color:#111827; }
.header .meta{ color:#374151; display:flex; align-items:center; gap:8px; flex-wrap:wrap; }
.header .dot{ opacity:.5 }
.body{ margin-top:16px; }
.body h3{ margin:0 0 8px; }
.desc{ color:#111827; }
.salary{ margin-top:12px; color:#111827; }

.actions{
  display:flex; gap:10px; margin-top:18px;
}
.btn.primary{
  background:#2563eb; border:2px solid #2563eb; color:#fff;
  padding:8px 14px; border-radius:10px;
}
.btn.ghost{
  background:#fff; border:2px solid #e5e7eb; color:#111827;
  padding:8px 14px; border-radius:10px;
}
</style>
