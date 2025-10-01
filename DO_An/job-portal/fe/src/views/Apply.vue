<script setup lang="ts">
import { ref, onMounted } from 'vue';
import { useRoute, useRouter } from 'vue-router';
import { getJob, applyJob, type Job } from '@/api/jobs';

const route = useRoute();
const router = useRouter();

const job = ref<Job | null>(null);
const loading = ref(true);
const error = ref<string | null>(null);

const coverLetter = ref('');
const cvUrl = ref('');
const submitting = ref(false);
const message = ref<string | null>(null);

onMounted(async () => {
  try {
    const id = Number(route.params.id);
    job.value = await getJob(id);
  } catch (e: any) {
    error.value = e.message || 'Không tải được thông tin công việc';
  } finally {
    loading.value = false;
  }
});

async function submit() {
  if (!job.value) return;
  message.value = null;

  if (!cvUrl.value.trim()) {
    message.value = 'Vui lòng nhập link CV (Google Drive/OneDrive/GitHub...)';
    return;
  }

  submitting.value = true;
  try {
    await applyJob(job.value.id, {
      coverLetter: coverLetter.value.trim(),
      cvUrl: cvUrl.value.trim(),
    });
    message.value = 'Đã gửi hồ sơ thành công!';
    setTimeout(() => router.push({ name: 'job-detail', params: { id: job.value!.id } }), 900);
  } catch (e: any) {
    message.value = e.message || 'Gửi hồ sơ thất bại';
  } finally {
    submitting.value = false;
  }
}
</script>

<template>
  <div class="container narrow">
    <h2 class="title">Ứng tuyển công việc</h2>

    <div v-if="loading">Đang tải...</div>
    <div v-else-if="error" class="err">{{ error }}</div>

    <div v-else class="card">
      <header class="job-head">
        <div class="job-title">{{ job!.title }}</div>
        <div class="job-meta">
          <span>{{ job!.company }}</span>
          <span>•</span>
          <span>{{ job!.location }}</span>
          <span v-if="job!.jobType">• {{ job!.jobType }}</span>
        </div>
      </header>

      <form class="form-rows" @submit.prevent="submit">
        <label class="row">
          <span class="lbl">Thư giới thiệu</span>
          <textarea v-model="coverLetter" rows="6"
                    placeholder="Giới thiệu ngắn về bản thân, kinh nghiệm, mong muốn..."></textarea>
        </label>

        <label class="row">
          <span class="lbl">Link CV</span>
          <input v-model="cvUrl" type="url" class="input"
                 placeholder="https://drive.google.com/..., https://github.com/..., ..." />
        </label>

        <div class="row actions">
          <button class="btn primary" :disabled="submitting">
            {{ submitting ? 'Đang gửi...' : 'Gửi hồ sơ' }}
          </button>
          <router-link class="btn ghost" :to="{ name: 'job-detail', params: { id: job!.id } }">Quay lại</router-link>
        </div>

        <p v-if="message" class="hint">{{ message }}</p>
      </form>
    </div>
  </div>
</template>

<style scoped>
.container.narrow { max-width: 860px; }
.title { text-align:center; margin: 0 0 14px; }
.err { color:#dc2626; }
.card{
  background:#fff; border:2px solid #e5e7eb; border-radius:16px;
  padding:18px; box-shadow:0 8px 20px rgba(0,0,0,.06);
}
.job-head { margin-bottom:10px; }
.job-title{ font-size:22px; font-weight:800; color:#111827; }
.job-meta{ color:#374151; display:flex; gap:8px; flex-wrap:wrap; margin-top:2px; }

.form-rows{ display:grid; gap:14px; }
.row{ display:grid; grid-template-columns: 180px 1fr; align-items:start; gap:10px; }
.lbl{ font-weight:600; color:#111827; padding-top:9px; }
.input, textarea{
  width:100%; padding:10px 12px; border:2px solid #d1d5db; border-radius:10px;
  outline:0;
}
textarea{ resize: vertical; min-height:112px; }

.actions{ grid-template-columns: 1fr; display:flex; gap:10px; justify-content:flex-end; }

.btn{ padding:10px 14px; border-radius:10px; border:2px solid #e5e7eb; background:#fff; cursor:pointer; }
.btn.primary{ background:#2563eb; border-color:#2563eb; color:#fff; }
.btn.ghost{ background:#fff; }
.hint{ margin: 6px 0 0; color:#065f46; }
</style>
