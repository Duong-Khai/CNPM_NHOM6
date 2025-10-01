<script setup lang="ts">
import { ref, computed, onMounted } from 'vue'
import { useRouter } from 'vue-router'
import { listJobs, type Job } from '@/api/jobs'
import { useAuth } from '@/stores/auth'

const keyword = ref(''), city = ref(''), industry = ref('')
const cities = ['Hà Nội','TP.HCM','Đà Nẵng','Cần Thơ','Bình Dương']
const industries = ['IT','Kế toán','Marketing','Bán hàng','Hành chính']
function searchJobs() {  }

const jobs = ref<Job[]>([])
const loading = ref(false)
const error = ref<string | null>(null)

const router = useRouter()
const { state, isLoggedIn } = useAuth()
const isEmployer = computed(() => state.user?.role === 'EMPLOYER')
const myEmployerId = computed(() => state.user?.userId || 0)

onMounted(async () => {
  loading.value = true
  try {
    jobs.value = await listJobs()
  } catch (e: any) {
    error.value = e.message || 'Không tải được danh sách việc'
  } finally {
    loading.value = false
  }
})

const filteredForRole = computed(() => {
  return isEmployer.value
    ? jobs.value.filter(j => j.employerId === myEmployerId.value)
    : jobs.value
})

const filteredJobs = computed(() => {
  const base = filteredForRole.value
  const kw = keyword.value.trim().toLowerCase()
  const ct = city.value
  const ind = industry.value.trim().toLowerCase()

  return base.filter(j => {
    const matchKw =
      !kw ||
      j.title.toLowerCase().includes(kw) ||
      j.company.toLowerCase().includes(kw) ||
      (j.description || '').toLowerCase().includes(kw)
    const matchCity = !ct || j.location === ct
    const matchIndustry = !ind || (j.jobType || '').toLowerCase().includes(ind)
    return matchKw && matchCity && matchIndustry
  })
})

function goApply(jobId: number) {
  if (!isLoggedIn.value) {
    router.push({ name: 'login', query: { redirect: `/jobs/${jobId}/apply` } })
    return
  }
  router.push({ name: 'apply', params: { id: jobId } })
}
</script>

<template>
  <div class="container">
    <h2 style="text-align:center;margin:0 0 18px">Tìm kiếm việc làm</h2>

    <form class="form-grid" @submit.prevent="searchJobs">
      <label> Tìm kiếm công việc
        <input v-model="keyword" class="input" type="text" placeholder="Nhập công việc cần tìm" />
      </label>
      <label> Tỉnh/Thành phố
        <select v-model="city" class="select">
          <option value="" disabled>Chọn Tỉnh/Thành</option>
          <option v-for="c in cities" :key="c" :value="c">{{ c }}</option>
        </select>
      </label>
      <label> Ngành nghề
        <select v-model="industry" class="select">
          <option value="" disabled>Chọn ngành nghề</option>
          <option v-for="i in industries" :key="i" :value="i">{{ i }}</option>
        </select>
      </label>
      <button class="btn-primary" style="width:140px">Tìm kiếm</button>
    </form>

    <hr style="margin:16px 0; border:0; border-top:1px solid #e5e7eb" />

    <div v-if="loading">Đang tải việc làm...</div>
    <div v-else-if="error" style="color:#dc2626">{{ error }}</div>

    <!-- ỨNG VIÊN -->
    <div v-else-if="!isEmployer" class="job-grid">
      <router-link
        v-for="j in filteredJobs"
        :key="j.id"
        class="job-item job-item--light job-link"
        :to="{ name:'job-detail', params:{ id: j.id } }"
      >
        <h3 style="text-align:center;margin:0 0 6px">{{ j.title }}</h3>
        <p style="text-align:center;margin:0 0 6px">
          {{ j.company }} · {{ j.location }} · {{ j.jobType }}
        </p>
        <p style="text-align:center;margin:0 0 10px">
          Mức lương: {{ j.salary.toLocaleString('vi-VN') }} đ
        </p>
        <div style="text-align:center">
          <button type="button" class="btn primary" @click.stop.prevent="goApply(j.id)">
            Ứng tuyển
          </button>
        </div>
      </router-link>

      <p v-if="!filteredJobs.length"
         style="grid-column:1/-1;text-align:center;color:#6b7280;margin-top:8px">
        Không tìm thấy tin phù hợp.
      </p>
    </div>

    <!-- NHÀ TUYỂN DỤNG -->
    <div v-else class="job-grid">
      <div
        v-for="j in filteredJobs"
        :key="j.id"
        class="job-item job-item--light"
      >
        <h3 style="text-align:center;margin:0 0 6px">{{ j.title }}</h3>
        <p style="text-align:center;margin:0 0 6px">
          {{ j.company }} · {{ j.location }} · {{ j.jobType }}
        </p>
        <p style="text-align:center;margin:0 0 10px">
          Mức lương: {{ j.salary.toLocaleString('vi-VN') }} đ
        </p>
        <div style="text-align:center; display:flex; gap:8px; justify-content:center;">
          <button type="button" class="btn primary"
                  @click="router.push({ name:'applicants', params:{ id: j.id } })">
            Xem hồ sơ
          </button>
          <router-link class="btn ghost" :to="{ name:'job-detail', params:{ id: j.id } }">
            Chi tiết
          </router-link>
        </div>
      </div>

      <p v-if="!filteredJobs.length"
         style="grid-column:1/-1;text-align:center;color:#6b7280;margin-top:8px">
        Không có tin tuyển dụng nào của bạn.
      </p>
    </div>
  </div>
</template>
