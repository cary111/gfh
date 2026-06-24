<template>
  <div class="countdown">
    <span class="label">距离活动结束：</span>
    <span class="time-item">{{ days }}</span>
    <span class="separator">天</span>
    <span class="time-item">{{ hours }}</span>
    <span class="separator">:</span>
    <span class="time-item">{{ minutes }}</span>
    <span class="separator">:</span>
    <span class="time-item">{{ seconds }}</span>
  </div>
</template>

<script setup>
import { ref, computed, onMounted, onUnmounted } from 'vue'

const props = defineProps({
  endTime: {
    type: Number,
    required: true
  }
})

const now = ref(Date.now())
let timer = null

onMounted(() => {
  timer = setInterval(() => {
    now.value = Date.now()
  }, 1000)
})

onUnmounted(() => {
  if (timer) {
    clearInterval(timer)
  }
})

const remaining = computed(() => {
  const diff = props.endTime - now.value
  return Math.max(0, diff)
})

const days = computed(() => {
  return String(Math.floor(remaining.value / (1000 * 60 * 60 * 24))).padStart(2, '0')
})

const hours = computed(() => {
  return String(Math.floor((remaining.value % (1000 * 60 * 60 * 24)) / (1000 * 60 * 60))).padStart(2, '0')
})

const minutes = computed(() => {
  return String(Math.floor((remaining.value % (1000 * 60 * 60)) / (1000 * 60))).padStart(2, '0')
})

const seconds = computed(() => {
  return String(Math.floor((remaining.value % (1000 * 60)) / 1000)).padStart(2, '0')
})
</script>

<style scoped>
.countdown {
  display: inline-flex;
  align-items: center;
  padding: 8px 12px;
  background: linear-gradient(135deg, #dc3545, #fd7e14);
  border-radius: 8px;
  color: white;
  margin-top: 8px;
}

.label {
  font-size: 14px;
  margin-right: 8px;
}

.time-item {
  display: inline-block;
  width: 36px;
  height: 36px;
  line-height: 36px;
  text-align: center;
  background-color: rgba(0, 0, 0, 0.3);
  border-radius: 4px;
  font-size: 18px;
  font-weight: bold;
}

.separator {
  margin: 0 4px;
  font-size: 18px;
  font-weight: bold;
}
</style>
