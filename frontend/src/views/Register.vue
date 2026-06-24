<template>
  <div class="auth-page">
    <div class="auth-container">
      <div class="auth-card">
        <div class="auth-header">
          <h2><i class="bi bi-person-plus me-2"></i>创建账户</h2>
          <p>加入我们，开始购物之旅</p>
        </div>
        <form @submit.prevent="handleRegister" class="auth-form">
          <div class="form-group">
            <label><i class="bi bi-person me-2"></i>用户名</label>
            <input type="text" v-model="form.username" class="form-control" placeholder="请输入用户名" required>
          </div>
          <div class="form-group">
            <label><i class="bi bi-lock me-2"></i>密码</label>
            <input type="password" v-model="form.password" class="form-control" placeholder="请输入密码" required>
          </div>
          <div class="form-group">
            <label><i class="bi bi-lock me-2"></i>确认密码</label>
            <input type="password" v-model="form.confirmPassword" class="form-control" placeholder="请再次输入密码" required>
          </div>
          <div class="form-group">
            <label><i class="bi bi-telephone me-2"></i>手机号（可选）</label>
            <input type="tel" v-model="form.phone" class="form-control" placeholder="请输入手机号">
          </div>
          <div class="form-group">
            <label><i class="bi bi-envelope me-2"></i>邮箱（可选）</label>
            <input type="email" v-model="form.email" class="form-control" placeholder="请输入邮箱">
          </div>
          <div v-if="error" class="error-message">
            <i class="bi bi-exclamation-circle me-2"></i>{{ error }}
          </div>
          <button type="submit" class="btn btn-primary btn-lg w-100" :disabled="loading">
            <span v-if="loading" class="spinner-border spinner-border-sm me-2"></span>
            {{ loading ? '注册中...' : '注册' }}
          </button>
        </form>
        <div class="auth-footer">
          <p>已有账户？<router-link to="/login">立即登录</router-link></p>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref } from 'vue'
import { useRouter } from 'vue-router'
import { request } from '../utils/request'

const router = useRouter()
const form = ref({
  username: '',
  password: '',
  confirmPassword: '',
  phone: '',
  email: ''
})
const loading = ref(false)
const error = ref('')

const handleRegister = async () => {
  error.value = ''
  
  if (form.value.password !== form.value.confirmPassword) {
    error.value = '两次输入的密码不一致'
    return
  }
  
  if (form.value.password.length < 6) {
    error.value = '密码长度不能少于6位'
    return
  }

  loading.value = true
  try {
    const res = await request.post('/api/user/register', {
      username: form.value.username,
      password: form.value.password,
      phone: form.value.phone || null,
      email: form.value.email || null
    })
    if (res.code === 200) {
      alert('注册成功！请登录')
      router.push('/login')
    } else {
      error.value = res.message || '注册失败'
    }
  } catch (e) {
    error.value = e.message || '注册失败，用户名可能已存在'
  } finally {
    loading.value = false
  }
}
</script>

<style scoped>
.auth-page {
  min-height: calc(100vh - 200px);
  display: flex;
  align-items: center;
  justify-content: center;
  padding: 2rem 0;
  margin: -2rem -2rem 0;
  background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
}

.auth-container {
  width: 100%;
  max-width: 420px;
  padding: 0 1rem;
}

.auth-card {
  background: white;
  border-radius: 20px;
  padding: 2.5rem;
  box-shadow: 0 20px 60px rgba(0, 0, 0, 0.3);
}

.auth-header {
  text-align: center;
  margin-bottom: 2rem;
}

.auth-header h2 {
  font-size: 1.8rem;
  font-weight: 700;
  color: #333;
  margin-bottom: 0.5rem;
}

.auth-header p {
  color: #888;
}

.form-group {
  margin-bottom: 1.25rem;
}

.form-group label {
  display: block;
  font-weight: 500;
  margin-bottom: 0.5rem;
  color: #555;
}

.form-control {
  padding: 0.8rem 1rem;
  border: 2px solid #e0e0e0;
  border-radius: 10px;
  font-size: 1rem;
  transition: all 0.3s ease;
}

.form-control:focus {
  border-color: #667eea;
  box-shadow: 0 0 0 3px rgba(102, 126, 234, 0.1);
}

.error-message {
  background: #fff5f5;
  color: #dc3545;
  padding: 0.75rem 1rem;
  border-radius: 8px;
  margin-bottom: 1rem;
  font-size: 0.9rem;
}

.btn-primary {
  background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
  border: none;
  padding: 0.8rem 2rem;
  font-size: 1.1rem;
  font-weight: 600;
  border-radius: 10px;
  transition: all 0.3s ease;
}

.btn-primary:hover:not(:disabled) {
  background: linear-gradient(135deg, #5568d3 0%, #6a3f91 100%);
  transform: translateY(-2px);
  box-shadow: 0 5px 20px rgba(102, 126, 234, 0.4);
}

.btn-primary:disabled {
  opacity: 0.7;
  cursor: not-allowed;
}

.auth-footer {
  text-align: center;
  margin-top: 1.5rem;
  padding-top: 1.5rem;
  border-top: 1px solid #eee;
}

.auth-footer p {
  color: #666;
  margin: 0;
}

.auth-footer a {
  color: #667eea;
  font-weight: 600;
  text-decoration: none;
}

.auth-footer a:hover {
  text-decoration: underline;
}
</style>
