<script setup lang="ts">
import HeroScene3D from '@/components/common/HeroScene3D.vue'

defineProps<{
  eyebrow?: string
  title: string
  subtitle?: string
  image?: string
  minHeight?: string | number
  brand?: string
  showScene?: boolean
}>()
</script>

<template>
  <section class="hero" :style="{ minHeight: minHeight || undefined }">
    <div class="hero-bg" :style="image ? { backgroundImage: `url(${image})` } : undefined" />
    <div class="hero-wash" />
    <div class="hero-grain" aria-hidden="true" />
    <HeroScene3D v-if="showScene !== false" />
    <div class="container-pad hero-content">
      <div class="hero-copy">
        <div class="brand-lockup">{{ brand || 'SPHILA' }}</div>
        <div v-if="eyebrow" class="eyebrow">{{ eyebrow }}</div>
        <h1 class="hero-title mb-3 mb-md-4">{{ title }}</h1>
        <p v-if="subtitle" class="hero-sub mb-6 mb-md-8">{{ subtitle }}</p>
        <div class="action-row">
          <slot name="actions" />
        </div>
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
  min-height: min(78vh, 720px);
}

.hero-bg {
  position: absolute;
  inset: 0;
  background:
    linear-gradient(135deg, #0f766e, #0369a1),
    #0f172a;
  background-size: cover;
  background-position: center;
  transform: scale(1.08);
  animation: hero-drift 18s ease-in-out infinite alternate;
}

.hero-wash {
  position: absolute;
  inset: 0;
  z-index: 0;
  background:
    linear-gradient(115deg, rgba(8, 47, 53, 0.82) 0%, rgba(8, 47, 53, 0.42) 38%, rgba(3, 60, 90, 0.35) 68%, rgba(3, 60, 90, 0.55) 100%),
    linear-gradient(180deg, rgba(15, 23, 42, 0.12) 0%, rgba(15, 23, 42, 0.72) 100%);
}

.hero-grain {
  position: absolute;
  inset: 0;
  z-index: 0;
  opacity: 0.18;
  pointer-events: none;
  background-image: radial-gradient(rgba(255, 255, 255, 0.35) 0.6px, transparent 0.7px);
  background-size: 3px 3px;
  mix-blend-mode: soft-light;
}

.hero-content {
  position: relative;
  z-index: 2;
  width: 100%;
  padding-top: calc(5rem + env(safe-area-inset-top, 0px));
  padding-bottom: calc(2.75rem + env(safe-area-inset-bottom, 0px));
}

.hero-copy {
  max-width: 760px;
}

.brand-lockup {
  font-family: var(--font-display);
  font-weight: 800;
  font-size: clamp(2.4rem, 10vw, 5.5rem);
  line-height: 0.92;
  letter-spacing: -0.045em;
  margin-bottom: 1rem;
  background: linear-gradient(120deg, #ffffff 20%, #99f6e4 55%, #bae6fd 100%);
  -webkit-background-clip: text;
  background-clip: text;
  color: transparent;
  animation: rise-in 0.9s var(--sphila-ease) both;
}

.eyebrow {
  text-transform: uppercase;
  letter-spacing: 0.16em;
  font-size: 0.72rem;
  font-weight: 700;
  color: #99f6e4;
  margin-bottom: 0.85rem;
  animation: rise-in 0.9s var(--sphila-ease) 0.08s both;
}

.hero-title {
  font-family: var(--font-display);
  font-weight: 700;
  font-size: clamp(1.55rem, 5.2vw, 2.75rem);
  line-height: 1.12;
  overflow-wrap: anywhere;
  animation: rise-in 0.95s var(--sphila-ease) 0.14s both;
  text-shadow: 0 10px 30px rgba(0, 0, 0, 0.25);
}

.hero-sub {
  opacity: 0.92;
  max-width: 560px;
  font-size: clamp(1rem, 3.2vw, 1.2rem);
  line-height: 1.55;
  animation: rise-in 1s var(--sphila-ease) 0.2s both;
}

.action-row {
  animation: rise-in 1s var(--sphila-ease) 0.28s both;
}

@keyframes hero-drift {
  from {
    transform: scale(1.08) translate3d(0, 0, 0);
  }
  to {
    transform: scale(1.14) translate3d(-1.5%, -1%, 0);
  }
}

@keyframes rise-in {
  from {
    opacity: 0;
    transform: translateY(18px);
  }
  to {
    opacity: 1;
    transform: translateY(0);
  }
}

@media (min-width: 960px) {
  .hero {
    min-height: 86vh;
  }

  .hero-content {
    padding-block: 6rem 4.5rem;
  }

  .hero-copy {
    max-width: 52%;
  }
}

@media (prefers-reduced-motion: reduce) {
  .hero-bg,
  .brand-lockup,
  .eyebrow,
  .hero-title,
  .hero-sub,
  .action-row {
    animation: none;
  }

  .hero-bg {
    transform: none;
  }
}
</style>
