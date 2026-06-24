<template>
  <div class="app-wrapper">
    <nav class="navbar navbar-expand-lg navbar-dark sticky-top">
      <div class="container">
        <router-link class="navbar-brand" to="/">
          <i class="bi bi-bag-heart-fill me-2"></i>
          电商平台
        </router-link>
        <button class="navbar-toggler" type="button" data-bs-toggle="collapse" data-bs-target="#navbarNav">
          <span class="navbar-toggler-icon"></span>
        </button>
        <div class="collapse navbar-collapse" id="navbarNav">
          <ul class="navbar-nav mx-auto">
            <li class="nav-item">
              <router-link class="nav-link" to="/">
                <i class="bi bi-house-door me-1"></i>首页
              </router-link>
            </li>
            <li class="nav-item">
              <router-link class="nav-link" to="/products">
                <i class="bi bi-grid me-1"></i>商品列表
              </router-link>
            </li>
            <li class="nav-item">
              <router-link class="nav-link position-relative" to="/cart">
                <i class="bi bi-cart3 me-1"></i>购物车
                <span v-if="cartStore.totalCount > 0" class="cart-badge">
                  {{ cartStore.totalCount > 99 ? '99+' : cartStore.totalCount }}
                </span>
              </router-link>
            </li>
            <li class="nav-item">
              <router-link class="nav-link" to="/orders">
                <i class="bi bi-receipt me-1"></i>订单列表
              </router-link>
            </li>
          </ul>
          <div class="navbar-nav">
            <template v-if="!isLogin">
              <li class="nav-item">
                <router-link class="btn btn-outline-light me-2" to="/login">
                  <i class="bi bi-box-arrow-in-right me-1"></i>登录
                </router-link>
              </li>
              <li class="nav-item">
                <router-link class="btn btn-light" to="/register">
                  <i class="bi bi-person-plus me-1"></i>注册
                </router-link>
              </li>
            </template>
            <template v-else>
              <li class="nav-item dropdown">
                <a class="nav-link dropdown-toggle user-menu" href="#" role="button" data-bs-toggle="dropdown">
                  <i class="bi bi-person-circle me-1"></i>{{ userInfo.username }}
                </a>
                <ul class="dropdown-menu dropdown-menu-end">
                  <li><a class="dropdown-item" @click="goOrders">
                    <i class="bi bi-receipt me-2"></i>我的订单
                  </a></li>
                  <li><hr class="dropdown-divider"></li>
                  <li><a class="dropdown-item text-danger" @click="handleLogout">
                    <i class="bi bi-box-arrow-right me-2"></i>退出登录
                  </a></li>
                </ul>
              </li>
            </template>
          </div>
        </div>
      </div>
    </nav>

    <main class="main-content">
      <router-view v-slot="{ Component }">
        <transition name="fade" mode="out-in">
          <component :is="Component" />
        </transition>
      </router-view>
    </main>

    <footer class="footer">
      <div class="container">
        <div class="row">
          <div class="col-md-4 mb-4 mb-md-0">
            <h5><i class="bi bi-bag-heart-fill me-2"></i>电商平台</h5>
            <p class="text-muted mb-0">专注品质，诚信经营</p>
          </div>
          <div class="col-md-4 mb-4 mb-md-0">
            <h6>客户服务</h6>
            <ul class="list-unstyled">
              <li><a href="#">帮助中心</a></li>
              <li><a href="#">联系客服</a></li>
              <li><a href="#">意见反馈</a></li>
            </ul>
          </div>
          <div class="col-md-4">
            <h6>关注我们</h6>
            <div class="social-links">
              <a href="#"><i class="bi bi-wechat"></i></a>
              <a href="#"><i class="bi bi-whatsapp"></i></a>
              <a href="#"><i class="bi bi-instagram"></i></a>
            </div>
          </div>
        </div>
        <hr class="my-4">
        <p class="text-center text-muted mb-0">© 2024 电商购物平台. All rights reserved.</p>
      </div>
    </footer>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { useRouter } from 'vue-router'
import { useCartStore } from './stores/cart'
import { request } from './utils/request'

const router = useRouter()
const cartStore = useCartStore()
const isLogin = ref(false)
const userInfo = ref({})

onMounted(async () => {
  try {
    const token = localStorage.getItem('token')
    if (token) {
      const res = await request.get('/api/user/info', {
        headers: { Authorization: `Bearer ${token}` }
      })
      if (res.code === 200) {
        isLogin.value = true
        userInfo.value = res.data
      }
    }
  } catch (e) {
    localStorage.removeItem('token')
  }
})

const goOrders = () => {
  router.push('/orders')
}

const handleLogout = async () => {
  try {
    const token = localStorage.getItem('token')
    await request.post('/api/user/logout', {}, {
      headers: { Authorization: `Bearer ${token}` }
    })
  } finally {
    localStorage.removeItem('token')
    isLogin.value = false
    userInfo.value = {}
    router.push('/login')
  }
}
</script>

<style>
@import url('https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.1/font/bootstrap-icons.css');

* {
  margin: 0;
  padding: 0;
  box-sizing: border-box;
}

body {
  font-family: 'PingFang SC', 'Microsoft YaHei', 'Helvetica Neue', Helvetica, Arial, sans-serif;
  background-color: #f5f6fa;
}

.app-wrapper {
  min-height: 100vh;
  display: flex;
  flex-direction: column;
}

.navbar {
  background: linear-gradient(135deg, #667eea 0%, #764ba2 100%) !important;
  box-shadow: 0 2px 10px rgba(102, 126, 234, 0.3);
  padding: 0.8rem 0;
}

.navbar-brand {
  font-weight: 700;
  font-size: 1.4rem;
}

.nav-link {
  font-weight: 500;
  padding: 0.6rem 1rem !important;
  border-radius: 20px;
  transition: all 0.3s ease;
}

.nav-link:hover {
  background: rgba(255, 255, 255, 0.15);
}

.cart-badge {
  position: absolute;
  top: -8px;
  right: -8px;
  background: #ff4757;
  color: white;
  font-size: 0.7rem;
  padding: 0.15rem 0.4rem;
  border-radius: 10px;
  font-weight: 600;
}

.user-menu {
  display: flex;
  align-items: center;
  gap: 0.5rem;
}

.btn-outline-light {
  border-radius: 20px;
  padding: 0.4rem 1.2rem;
}

.btn-light {
  border-radius: 20px;
  padding: 0.4rem 1.2rem;
  color: #667eea;
}

.dropdown-menu {
  border: none;
  border-radius: 12px;
  box-shadow: 0 10px 30px rgba(0, 0, 0, 0.15);
  padding: 0.5rem;
}

.dropdown-item {
  border-radius: 8px;
  padding: 0.6rem 1rem;
}

.dropdown-item:hover {
  background: #f0f0f0;
}

.main-content {
  flex: 1;
}

.footer {
  background: #2d3748;
  color: white;
  padding: 3rem 0 1.5rem;
  margin-top: auto;
}

.footer h5, .footer h6 {
  font-weight: 600;
}

.footer ul {
  padding: 0;
}

.footer ul li {
  margin-bottom: 0.5rem;
}

.footer a {
  color: rgba(255, 255, 255, 0.7);
  text-decoration: none;
  transition: color 0.3s ease;
}

.footer a:hover {
  color: white;
}

.social-links {
  display: flex;
  gap: 1rem;
}

.social-links a {
  width: 36px;
  height: 36px;
  background: rgba(255, 255, 255, 0.1);
  border-radius: 50%;
  display: flex;
  align-items: center;
  justify-content: center;
  font-size: 1.2rem;
}

.social-links a:hover {
  background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
}

.fade-enter-active, .fade-leave-active {
  transition: opacity 0.2s ease;
}

.fade-enter-from, .fade-leave-to {
  opacity: 0;
}

.container {
  max-width: 1200px;
}

.badge {
  font-weight: 500;
}
</style>
