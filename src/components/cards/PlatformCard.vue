<script setup lang="ts">
import { onBeforeUnmount, onMounted, ref } from 'vue'
import type { HostedPlatform } from '@/config/platforms'

defineProps<{
  platform: HostedPlatform
}>()

const card = ref<HTMLElement | null>(null)
const reduceMotion =
  typeof window !== 'undefined' && window.matchMedia('(prefers-reduced-motion: reduce)').matches

function onMove(e: MouseEvent) {
  if (reduceMotion || !card.value || window.matchMedia('(hover: none)').matches) return
  const rect = card.value.getBoundingClientRect()
  const x = (e.clientX - rect.left) / rect.width
  const y = (e.clientY - rect.top) / rect.height
  const rotY = (x - 0.5) * 14
  const rotX = (0.5 - y) * 10
  card.value.style.transform = `perspective(900px) rotateX(${rotX}deg) rotateY(${rotY}deg) translateY(-4px)`
}

function onLeave() {
  if (!card.value) return
  card.value.style.transform = ''
}

onMounted(() => {
  card.value?.addEventListener('mousemove', onMove)
  card.value?.addEventListener('mouseleave', onLeave)
})

onBeforeUnmount(() => {
  card.value?.removeEventListener('mousemove', onMove)
  card.value?.removeEventListener('mouseleave', onLeave)
})
</script>

<template>
  <a
    ref="card"
    class="platform-card"
    :href="platform.url"
    target="_blank"
    rel="noopener noreferrer"
  >
    <div class="platform-shine" aria-hidden="true" />
    <div class="platform-top">
      <div class="platform-icon" aria-hidden="true">
        <v-icon :icon="platform.icon" size="26" />
      </div>
      <span class="live-dot">Live</span>
    </div>

    <div class="platform-name">{{ platform.name }}</div>
    <div class="platform-cat">{{ platform.category }}</div>
    <p class="platform-desc">{{ platform.description }}</p>

    <div class="platform-benefits">
      <div class="platform-benefits-label">Benefits</div>
      <ul>
        <li v-for="benefit in platform.benefits" :key="benefit">
          <v-icon icon="mdi-check-circle" size="16" />
          <span>{{ benefit }}</span>
        </li>
      </ul>
    </div>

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
  min-height: 360px;
  padding: 1.35rem 1.35rem 1.25rem;
  border-radius: 22px;
  color: inherit;
  background:
    linear-gradient(165deg, rgba(255, 255, 255, 0.94), rgba(255, 255, 255, 0.74)),
    linear-gradient(135deg, rgba(13, 148, 136, 0.08), rgba(3, 105, 161, 0.06));
  border: 1px solid rgba(15, 118, 110, 0.14);
  box-shadow:
    0 18px 40px rgba(15, 54, 61, 0.08),
    0 1px 0 rgba(255, 255, 255, 0.7) inset;
  transition:
    transform 0.18s var(--sphila-ease),
    border-color 0.28s ease,
    box-shadow 0.28s ease;
  position: relative;
  overflow: hidden;
  transform-style: preserve-3d;
  will-change: transform;
}

.platform-shine {
  position: absolute;
  inset: -40% auto auto -30%;
  width: 60%;
  height: 80%;
  background: linear-gradient(120deg, rgba(255, 255, 255, 0.55), transparent 60%);
  transform: rotate(18deg);
  opacity: 0.45;
  pointer-events: none;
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
  transform: translateZ(24px);
}

.platform-icon {
  width: 52px;
  height: 52px;
  border-radius: 16px;
  display: grid;
  place-items: center;
  color: #0f766e;
  background: linear-gradient(145deg, rgba(13, 148, 136, 0.16), rgba(3, 105, 161, 0.12));
  box-shadow: 0 10px 20px rgba(13, 148, 136, 0.15);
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
  transform: translateZ(18px);
}

.platform-cat {
  margin-top: 0.3rem;
  font-size: 0.8rem;
  font-weight: 600;
  color: rgba(15, 54, 61, 0.55);
  transform: translateZ(14px);
}

.platform-desc {
  margin: 0.95rem 0 1rem;
  color: rgba(15, 54, 61, 0.72);
  font-size: 0.94rem;
  line-height: 1.55;
  transform: translateZ(10px);
}

.platform-benefits {
  margin: 0 0 1.25rem;
  flex: 1;
  transform: translateZ(10px);
}

.platform-benefits-label {
  font-size: 0.72rem;
  font-weight: 700;
  letter-spacing: 0.06em;
  text-transform: uppercase;
  color: #0f766e;
  margin-bottom: 0.45rem;
}

.platform-benefits ul {
  margin: 0;
  padding: 0;
  list-style: none;
  display: grid;
  gap: 0.4rem;
}

.platform-benefits li {
  display: flex;
  align-items: flex-start;
  gap: 0.4rem;
  font-size: 0.86rem;
  line-height: 1.4;
  color: rgba(15, 54, 61, 0.82);
}

.platform-benefits li .v-icon {
  color: #0d9488;
  margin-top: 0.12rem;
  flex-shrink: 0;
}

.platform-cta {
  display: inline-flex;
  align-items: center;
  gap: 0.35rem;
  margin-top: auto;
  font-weight: 700;
  color: #0f766e;
  transform: translateZ(22px);
}

@media (hover: hover) {
  .platform-card:hover {
    border-color: rgba(13, 148, 136, 0.35);
    box-shadow:
      0 28px 50px rgba(15, 54, 61, 0.16),
      0 1px 0 rgba(255, 255, 255, 0.75) inset;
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
