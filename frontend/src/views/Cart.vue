<template>
  <div>
    <h2>购物车</h2>
    <button @click="handleClearCart" class="btn btn-danger mb-4">清空购物车</button>
    
    <div v-if="cartStore.items.length === 0" class="alert alert-info">
      购物车为空，请去选购商品
    </div>

    <table v-else class="table table-striped">
      <thead>
        <tr>
          <th>商品图片</th>
          <th>商品名称</th>
          <th>单价</th>
          <th>数量</th>
          <th>小计</th>
          <th>操作</th>
        </tr>
      </thead>
      <tbody>
        <tr v-for="item in cartStore.items" :key="item.id">
          <td>
            <img :src="item.image || 'https://via.placeholder.com/100'" class="img-thumbnail" style="width: 100px;">
          </td>
          <td>{{ item.name }}</td>
          <td>
            <span v-if="item.salePrice" class="text-danger">¥{{ item.salePrice }}</span>
            <span v-else>¥{{ item.price }}</span>
          </td>
          <td>
            <button @click="cartStore.updateQuantity(item.id, item.quantity - 1)" class="btn btn-sm btn-outline-secondary">-</button>
            <span class="mx-2">{{ item.quantity }}</span>
            <button @click="cartStore.updateQuantity(item.id, item.quantity + 1)" class="btn btn-sm btn-outline-secondary">+</button>
          </td>
          <td>
            <span class="text-danger font-weight-bold">¥{{ (parseFloat(item.salePrice || item.price) * item.quantity).toFixed(2) }}</span>
          </td>
          <td>
            <button @click="cartStore.removeItem(item.id)" class="btn btn-sm btn-danger">删除</button>
          </td>
        </tr>
      </tbody>
      <tfoot>
        <tr>
          <td colspan="4" class="text-right font-weight-bold">合计：</td>
          <td class="text-danger font-weight-bold h4">¥{{ cartStore.totalPrice }}</td>
          <td>
            <button @click="checkout" class="btn btn-primary">去结算</button>
          </td>
        </tr>
      </tfoot>
    </table>
  </div>
</template>

<script setup>
import { useCartStore } from '../stores/cart'
import { request } from '../utils/request'

const cartStore = useCartStore()

const handleClearCart = () => {
  if (confirm('确定要清空购物车吗？')) {
    cartStore.clearCart()
  }
}

const checkout = async () => {
  const token = localStorage.getItem('token')
  if (!token) {
    window.location.href = '/login'
    return
  }

  try {
    for (const item of cartStore.items) {
      const order = {
        productId: item.id,
        quantity: item.quantity,
        totalPrice: (parseFloat(item.salePrice || item.price) * item.quantity).toFixed(2),
        address: '默认地址',
        phone: '13800138000',
        receiver: '用户'
      }
      await request.post('/api/orders/add', order)
    }
    cartStore.clearCart()
    window.location.href = '/success'
  } catch (e) {
    console.error('下单失败', e)
    alert('下单失败')
  }
}
</script>
