import { createRouter, createWebHistory } from 'vue-router'

const Home = () => import('../views/Home.vue')
const Login = () => import('../views/Login.vue')
const Register = () => import('../views/Register.vue')
const PostJob = () => import('../views/PostJob.vue')
const Apply = () => import('../views/Apply.vue')
const JobDetail = () => import('../views/JobDetail.vue');
const Applicants = () => import('../views/Applicants.vue');

export default createRouter({
  history: createWebHistory(),
  routes: [
    { path: '/', name: 'home', component: Home },
    { path: '/login', name: 'login', component: Login },
    { path: '/register', name: 'register', component: Register },
    { path: '/jobs/new', name: 'post-job', component: PostJob },
    { path: '/jobs/:id', name: 'job-detail', component: JobDetail, props: true },
    { path: '/jobs/:id/apply', name: 'apply', component: Apply, props: true },
    { path: '/jobs/:id/applicants', name: 'applicants', component: Applicants, props: true },
  ]
})
