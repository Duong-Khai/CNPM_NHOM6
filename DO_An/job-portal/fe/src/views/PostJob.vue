<script setup lang="ts">
import { ref, computed } from 'vue'
import { useRouter } from 'vue-router'
import { createJob, type CreateJobPayload } from '@/api/jobs'
import { getToken } from '@/api/http'

const router = useRouter()

const title = ref('')
const company = ref('')
const location = ref('')
const jobType = ref('')       
const description = ref('')
const salary = ref<number | ''>('')

const jobTypes = [
  { value: 'Full-time',  label: 'Toàn thời gian' },
  { value: 'Part-time',  label: 'Bán thời gian' },
  { value: 'Intern',     label: 'Thực tập' },
  { value: 'Contract',   label: 'Hợp đồng' },
]


const loading = ref(false)
const okMsg = ref<string | null>(null)
const errMsg = ref<string | null>(null)

function validate(): string | null {
  if (!title.value.trim()) return 'Vui lòng nhập tiêu đề công việc'
  if (!company.value.trim()) return 'Vui lòng nhập tên công ty'
  if (!location.value.trim()) return 'Vui lòng nhập địa điểm'
  if (!jobType.value) return 'Vui lòng chọn loại công việc'
  if (!description.value.trim()) return 'Vui lòng nhập mô tả'
  if (salary.value === '' || Number(salary.value) <= 0) return 'Vui lòng nhập mức lương hợp lệ'
  return null
}

async function postJob() {
  errMsg.value = null
  okMsg.value = null

  if (!getToken()) {
    errMsg.value = 'Bạn cần đăng nhập (nhà tuyển dụng) trước khi đăng tin.'
    return
  }

  const v = validate()
  if (v) { errMsg.value = v; return }

  const payload: CreateJobPayload = {
    title: title.value.trim(),
    company: company.value.trim(),
    location: location.value.trim(),
    jobType: jobType.value,                   
    description: description.value.trim(),
    salary: Number(salary.value),
  }

  loading.value = true
  try {
    const created = await createJob(payload)
    okMsg.value = 'Đăng tin thành công!'
    title.value = company.value = location.value = description.value = ''
    jobType.value = ''
    salary.value = ''
  } catch (e: any) {
    errMsg.value = e?.message || 'Có lỗi khi đăng tin'
  } finally {
    loading.value = false
  }
}
</script>

<template>
  <div class="container">
    <h2 style="text-align:center;margin:0 0 18px">Đăng tin tuyển dụng</h2>

    <form class="card" style="padding:20px" @submit.prevent="postJob">
      <div class="form-rows">
        <div class="field">
          <div>Nhập tiêu đề công việc</div>
          <input v-model="title" class="input" type="text" placeholder="VD: Frontend Developer" />
        </div>

        <div class="field">
          <div>Nhập tên công ty</div>
          <input v-model="company" class="input" type="text" placeholder="VD: Công ty ABC" />
        </div>

        <div class="field">
          <div>Nhập địa điểm làm việc</div>
          <input v-model="location" class="input" type="text" placeholder="VD: TP.HCM" />
        </div>

        <div class="field">
          <div>Loại công việc</div>
          <select v-model="jobType" class="select">
            <option value="" disabled>Chọn thời gian làm việc</option>
            <option v-for="opt in jobTypes" :key="opt.value" :value="opt.value">
              {{ opt.label }}
            </option>
          </select>
        </div>

        <div class="field">
          <div>Nhập mô tả công việc</div>
          <div>
            <textarea v-model="description" class="textarea" rows="6"
              placeholder="Mô tả công việc"></textarea>
          </div>
        </div>

        <div class="field">
          <div>Nhập mức lương</div>
          <input v-model.number="salary" class="input" type="number" min="0" placeholder="VD: 15000000" />
        </div>

        <div class="field" style="grid-template-columns: 240px auto">
          <div></div>
          <button class="btn-primary" :disabled="loading" style="max-width:220px">
            {{ loading ? 'Đang đăng...' : 'Đăng tin' }}
          </button>
        </div>

        <p v-if="okMsg" style="color:#16a34a;margin:8px 0 0">{{ okMsg }}</p>
        <p v-if="errMsg" style="color:#dc2626;margin:8px 0 0">{{ errMsg }}</p>
      </div>
    </form>
  </div>
</template>
