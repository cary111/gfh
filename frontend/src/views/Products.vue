<template>
  <div class="products-page">
    <div class="page-header">
      <h1 class="page-title">商品列表</h1>
      <p class="page-subtitle">发现更多优质商品</p>
    </div>

    <div class="container">
      <div class="filters">
        <div class="filter-group">
          <label>商品分类</label>
          <select v-model="category" class="form-select" @change="loadProducts">
            <option value="">全部分类</option>
            <option v-for="cat in categories" :key="cat" :value="cat">{{ cat }}</option>
          </select>
        </div>
        <div class="search-box">
          <input type="text" v-model="keyword" class="form-control" placeholder="搜索商品...">
        </div>
      </div>

      <div v-if="loading" class="loading-spinner">
        <div class="spinner"></div>
        <p>加载中...</p>
      </div>

      <div v-else-if="products.length === 0" class="empty-state">
        <i class="bi bi-inbox"></i>
        <p>暂无商品</p>
      </div>

      <div v-else class="products-grid">
        <div class="col-lg-4 col-md-6 mb-4" v-for="product in filteredProducts" :key="product.id">
          <div class="product-card">
            <div class="product-image-wrapper">
              <img :src="product.image || 'https://via.placeholder.com/400x300'" class="product-image" alt="商品图片">
              <SaleTag v-if="product.saleTag" :sale-tag="product.saleTag" />
              <div class="product-actions">
                <button class="action-btn" @click="viewDetail(product.id)" title="查看详情">
                  <i class="bi bi-eye"></i>
                </button>
                <button class="action-btn" @click="addToCart(product)" title="加入购物车">
                  <i class="bi bi-cart-plus"></i>
                </button>
              </div>
            </div>
            <div class="product-info">
              <span class="product-category">{{ product.category }}</span>
              <h5 class="product-name">{{ product.name }}</h5>
              <p class="product-desc">{{ product.description }}</p>
              <div class="product-footer">
                <div class="product-price">
                  <span v-if="product.salePrice" class="current-price">¥{{ product.salePrice }}</span>
                  <span v-if="product.salePrice" class="original-price"><s>¥{{ product.price }}</s></span>
                  <span v-if="!product.salePrice" class="current-price">¥{{ product.price }}</span>
                </div>
                <span class="product-stock">
                  <i class="bi bi-box"></i> {{ product.stock }}
                </span>
              </div>
            </div>
          </div>
        </div>
      </div>

      <div class="pagination-wrapper" v-if="totalPages > 1">
        <nav>
          <ul class="pagination">
            <li class="page-item" :class="{ disabled: page === 1 }">
              <a class="page-link" @click="changePage(page - 1)">
                <i class="bi bi-chevron-left"></i>
              </a>
            </li>
            <li class="page-item" v-for="p in visiblePages" :key="p" :class="{ active: p === page }">
              <a class="page-link" @click="changePage(p)">{{ p }}</a>
            </li>
            <li class="page-item" :class="{ disabled: page === totalPages }">
              <a class="page-link" @click="changePage(page + 1)">
                <i class="bi bi-chevron-right"></i>
              </a>
            </li>
          </ul>
        </nav>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref, computed, onMounted } from 'vue'
import { useRouter } from 'vue-router'
import { useCartStore } from '../stores/cart'
import { request } from '../utils/request'
import SaleTag from '../components/SaleTag.vue'

const router = useRouter()
const cartStore = useCartStore()
const products = ref([])
const categories = ref([])
const category = ref('')
const keyword = ref('')
const page = ref(1)
const size = ref(12)
const total = ref(0)
const loading = ref(true)

const totalPages = computed(() => Math.ceil(total.value / size.value))
const visiblePages = computed(() => {
  const pages = []
  const start = Math.max(1, page.value - 2)
  const end = Math.min(totalPages.value, page.value + 2)
  for (let i = start; i <= end; i++) {
    pages.push(i)
  }
  return pages
})
const filteredProducts = computed(() => {
  if (!keyword.value) return products.value
  return products.value.filter(p => 
    p.name.toLowerCase().includes(keyword.value.toLowerCase()) ||
    p.description.toLowerCase().includes(keyword.value.toLowerCase())
  )
})

onMounted(() => {
  loadProducts()
  loadCategories()
})

const loadProducts = async () => {
  loading.value = true
  try {
    const res = await request.get('/api/products/query/page', {
      params: { page: page.value, size: size.value, category: category.value || undefined }
    })
    if (res.code === 200) {
      products.value = res.data
      if (res.pagination) {
        total.value = res.pagination.total || res.data.length * 10
      }
    }
  } catch (e) {
    console.error('获取商品失败', e)
  } finally {
    loading.value = false
  }
}

const loadCategories = async () => {
  try {
    const res = await request.get('/api/products/query')
    if (res.code === 200) {
      const cats = new Set(res.data.map(p => p.category).filter(Boolean))
      categories.value = Array.from(cats)
    }
  } catch (e) {
    console.error('获取分类失败', e)
  }
}

const changePage = (newPage) => {
  if (newPage >= 1 && newPage <= totalPages.value) {
    page.value = newPage
    loadProducts()
    window.scrollTo({ top: 0, behavior: 'smooth' })
  }
}

const viewDetail = (id) => {
  router.push(`/product/${id}`)
}

const addToCart = (product) => {
  cartStore.addToCart(product)
  alert('已添加到购物车')
}
</script>

<style scoped>
.products-page {
  margin: -2rem -2rem 0;
  min-height: 100vh;
  background: #f5f6fa;
}

.page-header {
  background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
  color: white;
  padding: 3rem 2rem;
  text-align: center;
}

.page-title {
  font-size: 2.5rem;
  font-weight: 700;
  margin-bottom: 0.5rem;
}

.page-subtitle {
  font-size: 1.1rem;
  opacity: 0.9;
}

.filters {
  display: flex;
  justify-content: space-between;
  align-items: flex-end;
  padding: 2rem 0;
  gap: 1rem;
  flex-wrap: wrap;
}

.filter-group {
  display: flex;
  flex-direction: column;
  gap: 0.5rem;
}

.filter-group label {
  font-weight: 500;
  color: #666;
}

.filter-group select {
  min-width: 200px;
  padding: 0.6rem 1rem;
  border: 2px solid #e0e0e0;
  border-radius: 8px;
  background: white;
  cursor: pointer;
}

.search-box input {
  padding: 0.6rem 1rem;
  border: 2px solid #e0e0e0;
  border-radius: 8px;
  width: 250px;
}

.products-grid {
  display: flex;
  flex-wrap: wrap;
  margin: 0 -0.75rem;
}

.product-card {
  background: white;
  border-radius: 16px;
  overflow: hidden;
  box-shadow: 0 4px 15px rgba(0,0,0,0.06);
  transition: all 0.3s ease;
  height: 100%;
  display: flex;
  flex-direction: column;
}

.product-card:hover {
  transform: translateY(-6px);
  box-shadow: 0 12px 30px rgba(0,0,0,0.1);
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

.product-actions {
  position: absolute;
  top: 1rem;
  right: 1rem;
  display: flex;
  flex-direction: column;
  gap: 0.5rem;
  opacity: 0;
  transition: opacity 0.3s ease;
}

.product-card:hover .product-actions {
  opacity: 1;
}

.action-btn {
  width: 36px;
  height: 36px;
  border-radius: 50%;
  border: none;
  background: white;
  color: #333;
  cursor: pointer;
  transition: all 0.2s ease;
  display: flex;
  align-items: center;
  justify-content: center;
}

.action-btn:hover {
  background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
  color: white;
}

.product-info {
  padding: 1.25rem;
  flex: 1;
  display: flex;
  flex-direction: column;
}

.product-category {
  font-size: 0.75rem;
  color: #667eea;
  background: rgba(102, 126, 234, 0.1);
  padding: 0.25rem 0.75rem;
  border-radius: 20px;
  display: inline-block;
  margin-bottom: 0.75rem;
  width: fit-content;
}

.product-name {
  font-weight: 600;
  margin-bottom: 0.5rem;
  color: #333;
}

.product-desc {
  color: #888;
  font-size: 0.85rem;
  margin-bottom: 1rem;
  overflow: hidden;
  text-overflow: ellipsis;
  white-space: nowrap;
  flex: 1;
}

.product-footer {
  display: flex;
  justify-content: space-between;
  align-items: center;
}

.product-price {
  display: flex;
  align-items: center;
  gap: 0.5rem;
}

.current-price {
  font-size: 1.4rem;
  font-weight: 700;
  color: #ff4757;
}

.original-price {
  color: #999;
  font-size: 0.9rem;
}

.product-stock {
  font-size: 0.85rem;
  color: #888;
}

.pagination-wrapper {
  display: flex;
  justify-content: center;
  padding: 2rem 0;
}

.pagination {
  display: flex;
  gap: 0.5rem;
}

.page-item {
  cursor: pointer;
}

.page-link {
  width: 40px;
  height: 40px;
  display: flex;
  align-items: center;
  justify-content: center;
  border-radius: 8px;
  border: none;
  background: white;
  color: #333;
  text-decoration: none;
  transition: all 0.2s ease;
}

.page-item.active .page-link {
  background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
  color: white;
}

.page-link:hover {
  background: #f0f0f0;
}

.page-item.active .page-link:hover {
  background: linear-gradient(135deg, #5568d3 0%, #6a3f91 100%);
}

.loading-spinner, .empty-state {
  text-align: center;
  padding: 4rem;
}

.spinner {
  width: 50px;
  height: 50px;
  border: 4px solid #f0f0f0;
  border-top: 4px solid #667eea;
  border-radius: 50%;
  animation: spin 1s linear infinite;
  margin: 0 auto 1rem;
}

@keyframes spin {
  0% { transform: rotate(0deg); }
  100% { transform: rotate(360deg); }
}

.empty-state i {
  font-size: 4rem;
  color: #ddd;
  margin-bottom: 1rem;
}

@media (max-width: 768px) {
  .filters {
    flex-direction: column;
    align-items: stretch;
  }
  .search-box input, .filter-group select {
    width: 100%;
  }
}
</style>
