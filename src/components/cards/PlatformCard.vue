<script setup lang="ts">
import type { HostedPlatform } from '@/config/platforms'

defineProps<{
  platform: HostedPlatform
}>()
</script>

<template>
  <a
    class="platform-card"
    :href="platform.url"
    target="_blank"
    rel="noopener noreferrer"
  >
    <div class="platform-top">
      <div class="platform-icon" aria-hidden="true">
        <v-icon :icon="platform.icon" size="26" />
      </div>
      <span class="live-dot">Live</span>
    </div>

    <div class="platform-name">{{ platform.name }}</div>
    <div class="platform-cat">{{ platform.category }}</div>
    <p class="platform-desc">{{ platform.description }}</p>

    <div class="platform-cta">
      Visit platform
      <v-icon icon="mdi-arrow-top-right" size="18" />
    </div>
  </a>
</template>

<style scoped>
.platform-card {
  display: flex;
  flex-direction: column;
  height: 100%;
  min-height: 280px;
  padding: 1.35rem 1.35rem 1.25rem;
  border-radius: 22px;
  color: inherit;
  background:
    linear-gradient(165deg, rgba(255, 255, 255, 0.92), rgba(255, 255, 255, 0.72)),
    linear-gradient(135deg, rgba(13, 148, 136, 0.08), rgba(3, 105, 161, 0.06));
  border: 1px solid rgba(15, 118, 110, 0.14);
  box-shadow: 0 18px 40px rgba(15, 54, 61, 0.08);
  transition:
    transform 0.28s var(--sphila-ease),
    border-color 0.28s ease,
    box-shadow 0.28s ease;
  position: relative;
  overflow: hidden;
}

.platform-card::before {
  content: '';
  position: absolute;
  inset: 0 auto 0 0;
  width: 4px;
  background: linear-gradient(180deg, var(--teal), var(--ocean));
}

.platform-top {
  display: flex;
  align-items: center;
  justify-content: space-between;
  gap: 0.75rem;
  margin-bottom: 1.15rem;
}

.platform-icon {
  width: 52px;
  height: 52px;
  border-radius: 16px;
  display: grid;
  place-items: center;
  color: #0f766e;
  background: linear-gradient(145deg, rgba(13, 148, 136, 0.16), rgba(3, 105, 161, 0.12));
}

.live-dot {
  display: inline-flex;
  align-items: center;
  gap: 0.4rem;
  font-size: 0.72rem;
  font-weight: 700;
  letter-spacing: 0.04em;
  text-transform: uppercase;
  color: #047857;
}

.live-dot::before {
  content: '';
  width: 0.45rem;
  height: 0.45rem;
  border-radius: 50%;
  background: #10b981;
  box-shadow: 0 0 0 0 rgba(16, 185, 129, 0.55);
  animation: pulse 1.8s ease-out infinite;
}

.platform-name {
  font-family: var(--font-display);
  font-weight: 700;
  font-size: 1.25rem;
  line-height: 1.2;
  letter-spacing: -0.03em;
  overflow-wrap: anywhere;
}

.platform-cat {
  margin-top: 0.3rem;
  font-size: 0.8rem;
  font-weight: 600;
  color: rgba(15, 54, 61, 0.55);
}

.platform-desc {
  margin: 0.95rem 0 1.35rem;
  color: rgba(15, 54, 61, 0.72);
  font-size: 0.94rem;
  line-height: 1.55;
  flex: 1;
}

.platform-cta {
  display: inline-flex;
  align-items: center;
  gap: 0.35rem;
  margin-top: auto;
  font-weight: 700;
  color: #0f766e;
}

@media (hover: hover) {
  .platform-card:hover {
    transform: translateY(-6px);
    border-color: rgba(13, 148, 136, 0.35);
    box-shadow: 0 28px 50px rgba(15, 54, 61, 0.14);
  }

  .platform-card:hover .platform-cta {
    gap: 0.55rem;
  }
}

@keyframes pulse {
  0% {
    box-shadow: 0 0 0 0 rgba(16, 185, 129, 0.55);
  }
  70% {
    box-shadow: 0 0 0 8px rgba(16, 185, 129, 0);
  }
  100% {
    box-shadow: 0 0 0 0 rgba(16, 185, 129, 0);
  }
}

@media (prefers-reduced-motion: reduce) {
  .live-dot::before {
    animation: none;
  }

  .platform-card {
    transition: none;
  }
}
</style>
