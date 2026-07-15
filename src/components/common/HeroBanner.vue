<script setup lang="ts">
defineProps<{
  eyebrow?: string
  title: string
  subtitle?: string
  image?: string
  minHeight?: string | number
}>()
</script>

<template>
  <section class="hero" :style="{ minHeight: minHeight || '72vh' }">
    <div class="hero-bg" :style="image ? { backgroundImage: `url(${image})` } : undefined" />
    <div class="hero-overlay" />
    <div class="container-pad hero-content">
      <div v-if="eyebrow" class="eyebrow">{{ eyebrow }}</div>
      <h1 class="text-h3 text-md-h2 text-lg-h1 font-weight-bold mb-4">{{ title }}</h1>
      <p v-if="subtitle" class="text-body-1 text-md-h6 hero-sub mb-8">{{ subtitle }}</p>
      <div class="d-flex flex-wrap ga-3">
        <slot name="actions" />
      </div>
    </div>
  </section>
</template>

<style scoped>
.hero {
  position: relative;
  display: flex;
  align-items: flex-end;
  overflow: hidden;
  color: #fff;
}

.hero-bg {
  position: absolute;
  inset: 0;
  background:
    linear-gradient(135deg, rgba(13, 148, 136, 0.35), rgba(3, 105, 161, 0.45)),
    #0f172a;
  background-size: cover;
  background-position: center;
  transform: scale(1.02);
}

.hero-overlay {
  position: absolute;
  inset: 0;
  background: linear-gradient(180deg, rgba(15, 23, 42, 0.25) 0%, rgba(15, 23, 42, 0.78) 100%);
}

.hero-content {
  position: relative;
  z-index: 1;
  padding-block: 5rem 4rem;
  max-width: 820px;
  margin-left: auto;
  margin-right: auto;
  width: min(80%, 1400px);
}

.eyebrow {
  text-transform: uppercase;
  letter-spacing: 0.16em;
  font-size: 0.75rem;
  font-weight: 700;
  color: #99f6e4;
  margin-bottom: 0.85rem;
}

.hero-sub {
  opacity: 0.9;
  max-width: 620px;
}
</style>
