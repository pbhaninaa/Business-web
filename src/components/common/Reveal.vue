<script setup lang="ts">
import { ref } from 'vue'
import { useReveal } from '@/composables/useMotion'

const root = ref<HTMLElement | null>(null)
useReveal(root)
</script>

<template>
  <div ref="root" class="reveal">
    <slot />
  </div>
</template>
