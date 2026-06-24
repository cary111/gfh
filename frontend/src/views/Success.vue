<template>
  <div class="text-center">
    <div class="alert alert-success mt-5">
      <h1 class="display-4">下单成功！</h1>
      <p class="lead">感谢您的购买，订单正在处理中</p>
      <hr class="my-4">
      <p>您可以在订单列表中查看订单状态</p>
      <div class="mt-4">
        <router-link class="btn btn-primary mr-2" to="/products">继续购物</router-link>
        <router-link class="btn btn-outline-primary" to="/orders">查看订单</router-link>
      </div>
    </div>
  </div>
</template>
