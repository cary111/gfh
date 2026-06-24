<template>
  <span class="sale-tag" :class="tagClass">{{ saleTag }}</span>
</template>

<script setup>
import { computed } from 'vue'

const props = defineProps({
  saleTag: {
    type: String,
    required: true
  }
})

const tagClass = computed(() => {
  const tagMap = {
    '限时特惠': 'bg-red',
    '满减优惠': 'bg-orange',
    '新品上市': 'bg-green',
    '热销爆款': 'bg-purple',
    '特价': 'bg-yellow'
  }
  return tagMap[props.saleTag] || 'bg-red'
})
</script>

<style scoped>
.sale-tag {
  display: inline-block;
  padding: 2px 8px;
  border-radius: 4px;
  color: white;
  font-size: 12px;
  font-weight: bold;
  margin-bottom: 8px;
}

.bg-red {
  background-color: #dc3545;
}

.bg-orange {
  background-color: #fd7e14;
}

.bg-green {
  background-color: #28a745;
}

.bg-purple {
  background-color: #6f42c1;
}

.bg-yellow {
  background-color: #ffc107;
  color: #333;
}
</style>
