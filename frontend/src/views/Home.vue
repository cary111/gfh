<template>
  <div class="home-page">
    <!-- Hero Section -->
    <section class="hero-section">
      <div class="hero-overlay"></div>
      <div class="hero-content">
        <h1 class="hero-title">发现品质生活</h1>
        <p class="hero-subtitle">精选优质商品，让购物成为一种享受</p>
        <div class="hero-actions">
          <router-link class="btn btn-primary btn-lg me-3" to="/products">
            <i class="bi bi-bag-check me-2"></i>浏览商品
          </router-link>
          <router-link class="btn btn-outline-light btn-lg" to="/register">
            <i class="bi bi-person-plus me-2"></i>立即注册
          </router-link>
        </div>
      </div>
    </section>

    <!-- Features Section -->
    <section class="features-section py-5">
      <div class="container">
        <div class="row">
          <div class="col-md-4 feature-item">
            <div class="feature-icon">
              <i class="bi bi-shield-check"></i>
            </div>
            <h4>品质保障</h4>
            <p>严格筛选，品质保证</p>
          </div>
          <div class="col-md-4 feature-item">
            <div class="feature-icon">
              <i class="bi bi-truck"></i>
            </div>
            <h4>快速配送</h4>
            <p>下单即发货，送货上门</p>
          </div>
          <div class="col-md-4 feature-item">
            <div class="feature-icon">
              <i class="bi bi-headset"></i>
            </div>
            <h4>贴心服务</h4>
            <p>7x24小时在线客服</p>
          </div>
        </div>
      </div>
    </section>

    <!-- Products Section -->
    <section class="products-section py-5">
      <div class="container">
        <div class="section-header">
          <h2 class="section-title">热门商品</h2>
          <router-link class="view-more" to="/products">查看更多 <i class="bi bi-arrow-right"></i></router-link>
        </div>
        <div class="row">
          <div class="col-lg-4 col-md-6 mb-4" v-for="product in products" :key="product.id">
            <div class="product-card">
              <div class="product-image-wrapper">
                <img :src="product.image || 'https://via.placeholder.com/400x300'" class="product-image" alt="商品图片">
                <SaleTag v-if="product.saleTag" :sale-tag="product.saleTag" />
                <div class="product-overlay">
                  <router-link :to="'/product/' + product.id" class="btn btn-light">
                    <i class="bi bi-eye me-2"></i>查看详情
                  </router-link>
                </div>
              </div>
              <div class="product-info">
                <h5 class="product-name">{{ product.name }}</h5>
                <p class="product-desc">{{ product.description }}</p>
                <div class="product-price">
                  <span v-if="product.salePrice" class="current-price">¥{{ product.salePrice }}</span>
                  <span v-if="product.salePrice" class="original-price"><s>¥{{ product.price }}</s></span>
                  <span v-if="!product.salePrice" class="current-price">¥{{ product.price }}</span>
                </div>
                <button class="btn btn-primary btn-block mt-3" @click="addToCart(product)">
                  <i class="bi bi-cart-plus me-2"></i>加入购物车
                </button>
              </div>
            </div>
          </div>
        </div>
      </div>
    </section>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { useCartStore } from '../stores/cart'
import { request } from '../utils/request'
import SaleTag from '../components/SaleTag.vue'

const cartStore = useCartStore()
const products = ref([])

onMounted(async () => {
  try {
    const res = await request.get('/api/products/query/page', {
      params: { page: 1, size: 6 }
    })
    if (res.code === 200) {
      products.value = res.data
    }
  } catch (e) {
    console.error('获取商品失败', e)
  }
})

const addToCart = (product) => {
  cartStore.addItem(product)
  alert('已添加到购物车')
}
</script>

<style scoped>
.home-page {
  margin: -2rem -2rem 0;
}

.hero-section {
  position: relative;
  height: 500px;
  background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
  display: flex;
  align-items: center;
  justify-content: center;
  overflow: hidden;
}

.hero-overlay {
  position: absolute;
  top: 0;
  left: 0;
  right: 0;
  bottom: 0;
  background: url("data:image/svg+xml,%3Csvg width='60' height='60' viewBox='0 0 60 60' xmlns='http://www.w3.org/2000/svg'%3E%3Cg fill='none' fill-rule='evenodd'%3E%3Cg fill='%23ffffff' fill-opacity='0.05'%3E%3Cpath d='M36 34v-4h-2v4h-4v2h4v4h2v-4h4v-2h-4zm0-30V0h-2v4h-4v2h4v4h2V6h4V4h-4zM6 34v-4H4v4H0v2h4v4h2v-4h4v-2H6zM6 4V0H4v4H0v2h4v4h2V6h4V4H6z'/%3E%3C/g%3E%3C/g%3E%3C/svg%3E");
}

.hero-content {
  position: relative;
  z-index: 1;
  text-align: center;
  color: white;
}

.hero-title {
  font-size: 3.5rem;
  font-weight: 700;
  margin-bottom: 1rem;
  text-shadow: 2px 2px 4px rgba(0,0,0,0.2);
}

.hero-subtitle {
  font-size: 1.5rem;
  margin-bottom: 2rem;
  opacity: 0.95;
}

.hero-actions .btn {
  padding: 0.8rem 2rem;
  font-size: 1.1rem;
  border-radius: 50px;
}

.features-section {
  background: white;
}

.feature-item {
  text-align: center;
  padding: 2rem;
}

.feature-icon {
  width: 80px;
  height: 80px;
  margin: 0 auto 1rem;
  background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
  border-radius: 50%;
  display: flex;
  align-items: center;
  justify-content: center;
}

.feature-icon i {
  font-size: 2rem;
  color: white;
}

.feature-item h4 {
  font-weight: 600;
  margin-bottom: 0.5rem;
}

.feature-item p {
  color: #666;
}

.products-section {
  background: #f8f9fa;
}

.section-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 2rem;
}

.section-title {
  font-weight: 700;
  color: #333;
  position: relative;
  padding-left: 1rem;
}

.section-title::before {
  content: '';
  position: absolute;
  left: 0;
  top: 0;
  bottom: 0;
  width: 4px;
  background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
  border-radius: 2px;
}

.view-more {
  color: #667eea;
  text-decoration: none;
  font-weight: 500;
}

.view-more:hover {
  color: #764ba2;
}

.product-card {
  background: white;
  border-radius: 16px;
  overflow: hidden;
  box-shadow: 0 4px 15px rgba(0,0,0,0.08);
  transition: all 0.3s ease;
  height: 100%;
}

.product-card:hover {
  transform: translateY(-8px);
  box-shadow: 0 12px 30px rgba(0,0,0,0.12);
}

.product-image-wrapper {
  position: relative;
  height: 200px;
  overflow: hidden;
}

.product-image {
  width: 100%;
  height: 100%;
  object-fit: cover;
  transition: transform 0.3s ease;
}

.product-card:hover .product-image {
  transform: scale(1.05);
}

.product-overlay {
  position: absolute;
  top: 0;
  left: 0;
  right: 0;
  bottom: 0;
  background: rgba(0,0,0,0.5);
  display: flex;
  align-items: center;
  justify-content: center;
  opacity: 0;
  transition: opacity 0.3s ease;
}

.product-card:hover .product-overlay {
  opacity: 1;
}

.product-info {
  padding: 1.5rem;
}

.product-name {
  font-weight: 600;
  margin-bottom: 0.5rem;
  color: #333;
}

.product-desc {
  color: #888;
  font-size: 0.9rem;
  margin-bottom: 1rem;
  overflow: hidden;
  text-overflow: ellipsis;
  white-space: nowrap;
}

.product-price {
  display: flex;
  align-items: center;
  gap: 0.5rem;
}

.current-price {
  font-size: 1.5rem;
  font-weight: 700;
  color: #ff4757;
}

.original-price {
  color: #999;
  font-size: 0.9rem;
}

.btn-primary {
  background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
  border: none;
  padding: 0.6rem 1.5rem;
  border-radius: 25px;
}

.btn-primary:hover {
  background: linear-gradient(135deg, #5568d3 0%, #6a3f91 100%);
}

footer {
  margin-top: 0;
}
</style>
