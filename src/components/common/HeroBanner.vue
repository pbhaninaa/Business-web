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
  <section class="hero" :style="{ minHeight: minHeight || undefined }">
    <div class="hero-bg" :style="image ? { backgroundImage: `url(${image})` } : undefined" />
    <div class="hero-overlay" />
    <div class="container-pad hero-content">
      <div v-if="eyebrow" class="eyebrow">{{ eyebrow }}</div>
      <h1 class="hero-title font-weight-bold mb-3 mb-md-4">{{ title }}</h1>
      <p v-if="subtitle" class="hero-sub mb-6 mb-md-8">{{ subtitle }}</p>
      <div class="action-row">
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
  min-height: min(72vh, 640px);
}

.hero-bg {
  position: absolute;
  inset: 0;
  background:
    linear-gradient(135deg, rgba(13, 148, 136, 0.35), rgba(3, 105, 161, 0.45)),
    #0f172a;
  background-size: cover;
  background-position: center;
}

.hero-overlay {
  position: absolute;
  inset: 0;
  background: linear-gradient(180deg, rgba(15, 23, 42, 0.3) 0%, rgba(15, 23, 42, 0.82) 100%);
}

.hero-content {
  position: relative;
  z-index: 1;
  width: 100%;
  max-width: 820px;
  padding-top: calc(4rem + env(safe-area-inset-top, 0px));
  padding-bottom: calc(2.5rem + env(safe-area-inset-bottom, 0px));
}

.eyebrow {
  text-transform: uppercase;
  letter-spacing: 0.12em;
  font-size: 0.7rem;
  font-weight: 700;
  color: #99f6e4;
  margin-bottom: 0.75rem;
}

.hero-title {
  font-size: clamp(1.65rem, 6vw, 3.25rem);
  line-height: 1.15;
  word-break: break-word;
}

.hero-sub {
  opacity: 0.92;
  max-width: 620px;
  font-size: clamp(0.95rem, 3.4vw, 1.2rem);
  line-height: 1.55;
}

@media (min-width: 960px) {
  .hero {
    min-height: 72vh;
  }

  .hero-content {
    padding-block: 5rem 4rem;
  }
}
</style>
