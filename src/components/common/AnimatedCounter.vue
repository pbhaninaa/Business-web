<script setup lang="ts">
import { onMounted, onBeforeUnmount, ref } from 'vue'

const props = defineProps<{
  value: number
  suffix?: string
  duration?: number
}>()

const display = ref(0)
let raf = 0

onMounted(() => {
  const reduced = window.matchMedia('(prefers-reduced-motion: reduce)').matches
  if (reduced) {
    display.value = props.value
    return
  }

  const start = performance.now()
  const duration = props.duration ?? 1200

  const tick = (now: number) => {
    const t = Math.min(1, (now - start) / duration)
    const eased = 1 - Math.pow(1 - t, 3)
    display.value = Math.round(props.value * eased)
    if (t < 1) raf = requestAnimationFrame(tick)
  }

  raf = requestAnimationFrame(tick)
})

onBeforeUnmount(() => cancelAnimationFrame(raf))
</script>

<template>
  <div class="counter">
    <div class="value">{{ display }}{{ suffix || '' }}</div>
    <slot />
  </div>
</template>

<style scoped>
.value {
  font-size: clamp(1.8rem, 3vw, 2.6rem);
  font-weight: 800;
  letter-spacing: -0.03em;
  color: rgb(var(--v-theme-primary));
}
</style>
