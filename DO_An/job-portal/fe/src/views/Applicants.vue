<script setup lang="ts">
import { onMounted, ref, computed } from 'vue';
import { useRoute, useRouter } from 'vue-router';
import { getJob, listApplications, type Job, type ApplicationRow } from '@/api/jobs';

const route = useRoute();
const router = useRouter();

const job = ref<Job | null>(null);
const rows = ref<ApplicationRow[]>([]);
const loading = ref(true);
const error = ref<string | null>(null);

onMounted(async () => {
  try {
    const id = Number(route.params.id);
    job.value = await getJob(id);
    rows.value = await listApplications(id);
  } catch (e: any) {
    error.value = e.message || 'Không tải được danh sách hồ sơ';
  } finally {
    loading.value = false;
  }
});

function fmtDate(iso: string) {
  if (!iso) return '';
  const d = new Date(iso);
  if (isNaN(+d)) return '';
  const dd = d.getDate().toString().padStart(2, '0');
  const mm = (d.getMonth() + 1).toString().padStart(2, '0');
  const yyyy = d.getFullYear();
  const hh = d.getHours().toString().padStart(2, '0');
  const mi = d.getMinutes().toString().padStart(2, '0');
  return `${hh}:${mi} ${dd}/${mm}/${yyyy}`;
}
</script>

<template>
  <div class="container wide">
    <h2 class="title">Hồ sơ ứng tuyển – {{ job?.title }}</h2>

    <div v-if="loading">Đang tải...</div>
    <div v-else-if="error" class="err">{{ error }}</div>

    <div v-else class="card">
      <div class="table-wrap">
        <table class="table">
          <thead>
            <tr>
              <th style="min-width:200px">Ứng viên</th>
              <th style="min-width:220px">Email</th>
              <th style="min-width:140px">CV</th>
              <th>Thư</th>
              <th style="min-width:160px" class="txt-right">Ngày nộp</th>
            </tr>
          </thead>
          <tbody>
            <tr v-if="!rows.length">
              <td colspan="5" class="empty">Chưa có hồ sơ nào</td>
            </tr>
            <tr v-for="r in rows" :key="r.id">
              <td class="bold">{{ r.fullName }}</td>
              <td>
                <a :href="`mailto:${r.email}`">{{ r.email }}</a>
              </td>
              <td>
                <a v-if="r.cvUrl" :href="r.cvUrl" target="_blank" rel="noopener">Mở CV</a>
                <span v-else class="muted">—</span>
              </td>
              <td class="ellipsis" :title="r.coverLetter || ''">{{ r.coverLetter }}</td>
              <td class="txt-right">{{ fmtDate(r.createdAt) }}</td>
            </tr>
          </tbody>
        </table>
      </div>

      <div class="actions">
        <router-link class="btn ghost" :to="{ name:'home' }">Quay lại</router-link>
      </div>
    </div>
  </div>
</template>

<style scoped>
.container.wide{ max-width: 1100px; }
.title{ text-align:center; margin:0 0 14px; }
.err{ color:#dc2626; }

.card{
  background:#fff; border:2px solid #e5e7eb; border-radius:16px;
  padding:16px; box-shadow:0 8px 18px rgba(0,0,0,.06);
}

.table-wrap{ overflow:auto; }
.table{
  width:100%; border-collapse:collapse; font-size:15px;
}
.table thead th{
  text-align:left; background:#f8fafc; color:#111827;
  border-bottom:2px solid #e5e7eb; padding:10px 12px; font-weight:700;
  position:sticky; top:0; z-index:1;
}
.table tbody td{
  border-bottom:1px solid #f1f5f9; padding:10px 12px; vertical-align:top;
}
.table tbody tr:nth-child(odd){ background:#fcfdff; }

.bold{ font-weight:600; color:#111827; }
.muted{ color:#94a3b8; }
.txt-right{ text-align:right; }
.ellipsis{
  max-width: 420px; overflow: hidden; text-overflow: ellipsis; white-space: nowrap;
}
.empty{ text-align:center; color:#6b7280; }

.actions{ margin-top:12px; display:flex; justify-content:flex-end; }
.btn{ padding:10px 14px; border-radius:10px; border:2px solid #e5e7eb; background:#fff; cursor:pointer; }
.btn.ghost{ background:#fff; }
</style>
