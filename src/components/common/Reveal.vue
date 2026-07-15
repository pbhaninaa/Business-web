<script setup lang="ts">
import { ref } from 'vue'
import { useReveal } from '@/composables/useMotion'

defineProps<{
  delay?: number
}>()

const root = ref<HTMLElement | null>(null)
useReveal(root)
</script>

<template>
  <div ref="root" class="reveal" :style="delay ? { transitionDelay: `${delay}ms` } : undefined">
    <slot />
  </div>
</template>
