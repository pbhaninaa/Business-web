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
    <h2 class="section-heading">{{ title }}</h2>
    <p v-if="subtitle" class="section-sub">{{ subtitle }}</p>
  </div>
</template>

<style scoped>
.section-title {
  max-width: 760px;
}

.eyebrow {
  display: inline-block;
  text-transform: uppercase;
  letter-spacing: 0.14em;
  font-size: 0.72rem;
  font-weight: 700;
  color: #0f766e;
  margin-bottom: 0.75rem;
}

.section-heading {
  font-family: var(--font-display);
  font-weight: 700;
  font-size: clamp(1.55rem, 4.8vw, 2.55rem);
  line-height: 1.15;
  letter-spacing: -0.03em;
  overflow-wrap: anywhere;
  margin: 0 0 0.85rem;
  color: #0b1f2a;
}

.section-sub {
  margin: 0;
  color: rgba(11, 31, 42, 0.68);
  font-size: clamp(0.98rem, 2.6vw, 1.08rem);
  line-height: 1.6;
}
</style>
