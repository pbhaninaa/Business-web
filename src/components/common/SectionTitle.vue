<script setup lang="ts">
defineProps<{
  eyebrow?: string
  title: string
  subtitle?: string
  align?: 'left' | 'center'
}>()
</script>

<template>
  <div class="section-title" :class="align === 'center' ? 'text-center mx-auto' : ''">
    <div v-if="eyebrow" class="eyebrow">{{ eyebrow }}</div>
    <h2 class="section-heading font-weight-bold mb-3">{{ title }}</h2>
    <p v-if="subtitle" class="text-body-2 text-md-body-1 text-medium-emphasis mb-0">{{ subtitle }}</p>
  </div>
</template>

<style scoped>
.section-title {
  max-width: 760px;
}

.section-heading {
  font-size: clamp(1.35rem, 5vw, 2.1rem);
  line-height: 1.25;
  overflow-wrap: anywhere;
}

.eyebrow {
  text-transform: uppercase;
  letter-spacing: 0.12em;
  font-size: 0.7rem;
  font-weight: 700;
  color: rgb(var(--v-theme-primary));
  margin-bottom: 0.65rem;
}
</style>
