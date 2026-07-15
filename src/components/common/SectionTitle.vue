<script setup lang="ts">
defineProps<{
  eyebrow?: string
  title: string
  subtitle?: string
  align?: 'left' | 'center'
}>()
</script>

<template>
  <div class="section-title" :class="align === 'center' ? 'text-center mx-auto' : ''" style="max-width: 760px">
    <div v-if="eyebrow" class="eyebrow">{{ eyebrow }}</div>
    <h2 class="text-h4 text-md-h3 font-weight-bold mb-3">{{ title }}</h2>
    <p v-if="subtitle" class="text-body-1 text-medium-emphasis mb-0">{{ subtitle }}</p>
  </div>
</template>

<style scoped>
.eyebrow {
  text-transform: uppercase;
  letter-spacing: 0.14em;
  font-size: 0.72rem;
  font-weight: 700;
  color: rgb(var(--v-theme-primary));
  margin-bottom: 0.65rem;
}
</style>
