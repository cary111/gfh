<template>
  <div v-if="product" class="row">
    <div class="col-md-6">
      <img :src="product.image || 'https://via.placeholder.com/500'" class="img-fluid" alt="商品图片">
    </div>
    <div class="col-md-6">
      <h1>{{ product.name }}</h1>
      <SaleTag v-if="product.saleTag" :sale-tag="product.saleTag" />
      <Countdown v-if="product.saleEndTime" :end-time="product.saleEndTime" />
      <p class="mt-4">{{ product.description }}</p>
      <div class="mt-4">
        <span v-if="product.salePrice" class="text-danger h2 font-weight-bold">¥{{ product.salePrice }}</span>
        <span v-if="product.salePrice" class="text-muted ml-3"><s>¥{{ product.price }}</s></span>
        <span v-else class="text-danger h2 font-weight-bold">¥{{ product.price }}</span>
      </div>
      <div class="mt-4">
        <span class="text-muted">库存：{{ product.stock }}件</span>
      </div>
      <div class="mt-4">
        <span class="text-muted">分类：{{ product.category }}</span>
      </div>
      <div class="mt-6">
        <div class="form-group">
          <label>数量：</label>
          <input type="number" v-model="quantity" min="1" :max="product.stock" class="form-control w-25 d-inline-block">
        </div>
        <button @click="addToCart" class="btn btn-primary mr-2">加入购物车</button>
        <button @click="buyNow" class="btn btn-danger">立即购买</button>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { useRoute } from 'vue-router'
import { request } from '../utils/request'
import { useCartStore } from '../stores/cart'
import SaleTag from '../components/SaleTag.vue'
import Countdown from '../components/Countdown.vue'

const route = useRoute()
const cartStore = useCartStore()
const product = ref(null)
const quantity = ref(1)

onMounted(async () => {
  try {
    const res = await request.get(`/api/products/query/${route.params.id}`)
    if (res.code === 200) {
      product.value = res.data
    }
  } catch (e) {
    console.error('获取商品详情失败', e)
  }
})

const addToCart = () => {
  for (let i = 0; i < quantity.value; i++) {
    cartStore.addItem(product.value)
  }
  alert('已加入购物车')
}

const buyNow = () => {
  for (let i = 0; i < quantity.value; i++) {
    cartStore.addItem(product.value)
  }
  window.location.href = '/cart'
}
</script>
