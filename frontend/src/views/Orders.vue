<template>
  <div>
    <h2>我的订单</h2>
    
    <div v-if="orders.length === 0" class="alert alert-info">
      暂无订单
    </div>

    <div v-else class="list-group">
      <div v-for="order in orders" :key="order.id" class="list-group-item">
        <div class="d-flex justify-content-between align-items-center">
          <div>
            <h5>订单号：{{ order.orderNo }}</h5>
            <p>商品ID：{{ order.productId }}</p>
            <p>数量：{{ order.quantity }}</p>
            <p>总价：¥{{ order.totalPrice }}</p>
          </div>
          <div>
            <span class="badge" :class="getStatusClass(order.status)">{{ getStatusText(order.status) }}</span>
            <p class="text-muted text-sm">{{ formatTime(order.createdAt) }}</p>
          </div>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { request } from '../utils/request'

const orders = ref([])

const getStatusClass = (status) => {
  const map = {
    'pending': 'badge-warning',
    'paid': 'badge-info',
    'shipped': 'badge-primary',
    'completed': 'badge-success',
    'cancelled': 'badge-danger'
  }
  return map[status] || 'badge-secondary'
}

const getStatusText = (status) => {
  const map = {
    'pending': '待支付',
    'paid': '已支付',
    'shipped': '已发货',
    'completed': '已完成',
    'cancelled': '已取消'
  }
  return map[status] || status
}

const formatTime = (timestamp) => {
  return new Date(timestamp).toLocaleString()
}

onMounted(async () => {
  try {
    const res = await request.get('/api/orders/query')
    if (res.code === 200) {
      orders.value = res.data
    }
  } catch (e) {
    console.error('获取订单失败', e)
  }
})
</script>
