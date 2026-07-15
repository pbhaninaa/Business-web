<script setup lang="ts">
import { onMounted, onBeforeUnmount, ref, watch } from 'vue'
import { useRoute, useRouter } from 'vue-router'
import { company } from '@/config/company'
import { actionNav, primaryNav } from '@/config/navigation'
import { useThemeStore } from '@/stores/theme'

const route = useRoute()
const router = useRouter()
const themeStore = useThemeStore()

const mobileOpen = ref(false)
const scrolled = ref(false)

function onScroll() {
  scrolled.value = window.scrollY > 12
}

function isActive(item: { to: string; exact?: boolean }) {
  if (item.to.includes('#')) {
    return route.path === '/' && (route.hash === '#platforms' || item.to.endsWith('#platforms'))
  }
  if (item.exact) return route.path === item.to
  return route.path === item.to || route.path.startsWith(`${item.to}/`)
}

function goTo(item: { to: string }) {
  mobileOpen.value = false
  if (item.to.includes('#')) {
    const hash = item.to.slice(item.to.indexOf('#'))
    if (route.path === '/') {
      router.replace({ hash })
      const el = document.querySelector(hash)
      el?.scrollIntoView({ behavior: 'smooth' })
    } else {
      router.push({ path: '/', hash })
    }
    return
  }
  router.push(item.to)
}

watch(
  () => route.fullPath,
  () => {
    mobileOpen.value = false
  },
)

watch(mobileOpen, (open) => {
  document.body.style.overflow = open ? 'hidden' : ''
})

onMounted(() => {
  window.addEventListener('scroll', onScroll, { passive: true })
  onScroll()
})

onBeforeUnmount(() => {
  window.removeEventListener('scroll', onScroll)
  document.body.style.overflow = ''
})
</script>

<template>
  <header class="app-nav" :class="{ 'app-nav--scrolled': scrolled, 'app-nav--open': mobileOpen }">
    <div class="container-pad nav-inner">
      <RouterLink to="/" class="brand" aria-label="SPHILA Group home">
        <span class="brand-mark" aria-hidden="true">SG</span>
        <span class="brand-text">
          <strong>{{ company.shortName }}</strong>
          <small>Group</small>
        </span>
      </RouterLink>

      <nav class="nav-pill d-none d-lg-flex" aria-label="Primary">
        <button
          v-for="item in primaryNav"
          :key="item.to"
          type="button"
          class="nav-link"
          :class="{ 'is-active': isActive(item) }"
          @click="goTo(item)"
        >
          {{ item.label }}
        </button>
      </nav>

      <div class="nav-actions d-none d-lg-flex">
        <button
          type="button"
          class="icon-btn"
          :aria-label="themeStore.mode === 'light' ? 'Switch to dark mode' : 'Switch to light mode'"
          @click="themeStore.toggle()"
        >
          <v-icon :icon="themeStore.mode === 'light' ? 'mdi-weather-night' : 'mdi-white-balance-sunny'" size="20" />
        </button>
        <RouterLink
          v-for="item in actionNav"
          :key="item.to"
          class="cta-btn"
          :to="item.to"
        >
          {{ item.label }}
        </RouterLink>
      </div>

      <div class="mobile-tools d-flex d-lg-none">
        <button
          type="button"
          class="icon-btn"
          :aria-label="themeStore.mode === 'light' ? 'Switch to dark mode' : 'Switch to light mode'"
          @click="themeStore.toggle()"
        >
          <v-icon :icon="themeStore.mode === 'light' ? 'mdi-weather-night' : 'mdi-white-balance-sunny'" size="20" />
        </button>
        <button
          type="button"
          class="menu-btn"
          :aria-expanded="mobileOpen ? 'true' : 'false'"
          aria-label="Toggle menu"
          @click="mobileOpen = !mobileOpen"
        >
          <span class="menu-bar" />
          <span class="menu-bar" />
        </button>
      </div>
    </div>

    <Transition name="drawer">
      <div v-if="mobileOpen" class="mobile-shell d-lg-none">
        <button type="button" class="mobile-backdrop" aria-label="Close menu" @click="mobileOpen = false" />
        <div class="mobile-panel">
          <div class="mobile-label">Navigate</div>
          <button
            v-for="item in primaryNav"
            :key="item.to"
            type="button"
            class="mobile-link"
            :class="{ 'is-active': isActive(item) }"
            @click="goTo(item)"
          >
            <span>{{ item.label }}</span>
            <v-icon icon="mdi-arrow-right" size="18" />
          </button>
          <RouterLink
            v-for="item in actionNav"
            :key="item.to"
            class="mobile-cta"
            :to="item.to"
            @click="mobileOpen = false"
          >
            {{ item.label }}
          </RouterLink>
        </div>
      </div>
    </Transition>
  </header>
</template>

<style scoped>
.app-nav {
  position: sticky;
  top: 0;
  z-index: 120;
  transition:
    background 0.28s ease,
    border-color 0.28s ease,
    box-shadow 0.28s ease;
  background: rgba(244, 250, 249, 0.72);
  backdrop-filter: blur(18px) saturate(1.2);
  border-bottom: 1px solid transparent;
}

.app-nav--scrolled {
  background: rgba(255, 255, 255, 0.86);
  border-bottom-color: rgba(13, 148, 136, 0.12);
  box-shadow: 0 12px 36px rgba(15, 54, 61, 0.08);
}

.app-nav--open {
  background: rgba(255, 255, 255, 0.96);
}

.nav-inner {
  min-height: 72px;
  display: grid;
  grid-template-columns: 1fr auto 1fr;
  align-items: center;
  gap: 0.75rem;
  padding-top: env(safe-area-inset-top, 0px);
}

.brand {
  display: inline-flex;
  align-items: center;
  gap: 0.7rem;
  color: inherit;
  justify-self: start;
  min-width: 0;
}

.brand-mark {
  width: 42px;
  height: 42px;
  border-radius: 14px;
  display: grid;
  place-items: center;
  background: linear-gradient(135deg, #0d9488, #0369a1);
  color: #fff;
  font-family: var(--font-display);
  font-weight: 800;
  font-size: 0.85rem;
  letter-spacing: 0.02em;
  box-shadow: 0 10px 22px rgba(13, 148, 136, 0.28);
  flex-shrink: 0;
}

.brand-text {
  display: flex;
  flex-direction: column;
  line-height: 1.05;
  min-width: 0;
}

.brand-text strong {
  font-family: var(--font-display);
  font-size: 1.05rem;
  font-weight: 800;
  letter-spacing: -0.04em;
}

.brand-text small {
  font-size: 0.68rem;
  font-weight: 600;
  letter-spacing: 0.08em;
  text-transform: uppercase;
  color: rgba(11, 31, 42, 0.5);
}

.nav-pill {
  justify-self: center;
  align-items: center;
  gap: 0.2rem;
  padding: 0.3rem;
  border-radius: 999px;
  background: rgba(255, 255, 255, 0.7);
  border: 1px solid rgba(13, 148, 136, 0.12);
  box-shadow: 0 8px 24px rgba(15, 54, 61, 0.05);
}

.nav-link {
  appearance: none;
  border: 0;
  background: transparent;
  cursor: pointer;
  font: inherit;
  font-size: 0.88rem;
  font-weight: 650;
  color: rgba(11, 31, 42, 0.68);
  padding: 0.55rem 1rem;
  border-radius: 999px;
  transition:
    color 0.2s ease,
    background 0.2s ease;
}

.nav-link:hover {
  color: #0f766e;
  background: rgba(13, 148, 136, 0.08);
}

.nav-link.is-active {
  color: #fff;
  background: linear-gradient(135deg, #0d9488, #0369a1);
  box-shadow: 0 8px 18px rgba(13, 148, 136, 0.28);
}

.nav-actions {
  justify-self: end;
  align-items: center;
  gap: 0.55rem;
}

.icon-btn,
.menu-btn {
  appearance: none;
  border: 1px solid rgba(13, 148, 136, 0.14);
  background: rgba(255, 255, 255, 0.7);
  color: #0b1f2a;
  width: 42px;
  height: 42px;
  border-radius: 14px;
  display: grid;
  place-items: center;
  cursor: pointer;
  transition:
    background 0.2s ease,
    border-color 0.2s ease;
}

.icon-btn:hover,
.menu-btn:hover {
  background: #fff;
  border-color: rgba(13, 148, 136, 0.28);
}

.cta-btn {
  display: inline-flex;
  align-items: center;
  justify-content: center;
  min-height: 42px;
  padding: 0 1.15rem;
  border-radius: 14px;
  font-size: 0.88rem;
  font-weight: 700;
  color: #fff;
  background: linear-gradient(135deg, #0d9488, #0369a1);
  box-shadow: 0 10px 22px rgba(13, 148, 136, 0.28);
  transition: transform 0.2s ease, box-shadow 0.2s ease;
}

.cta-btn:hover {
  transform: translateY(-1px);
  box-shadow: 0 14px 28px rgba(13, 148, 136, 0.34);
}

.mobile-tools {
  justify-self: end;
  align-items: center;
  gap: 0.45rem;
}

.menu-btn {
  gap: 5px;
  display: flex;
  flex-direction: column;
  justify-content: center;
  align-items: center;
}

.menu-bar {
  width: 16px;
  height: 2px;
  border-radius: 2px;
  background: currentColor;
  transition: transform 0.25s ease, opacity 0.25s ease;
}

.app-nav--open .menu-bar:first-child {
  transform: translateY(3.5px) rotate(45deg);
}

.app-nav--open .menu-bar:last-child {
  transform: translateY(-3.5px) rotate(-45deg);
}

.mobile-shell {
  position: fixed;
  inset: 0;
  z-index: 110;
}

.mobile-backdrop {
  appearance: none;
  border: 0;
  position: absolute;
  inset: 0;
  background: rgba(11, 31, 42, 0.42);
  backdrop-filter: blur(4px);
}

.mobile-panel {
  position: absolute;
  left: 0.85rem;
  right: 0.85rem;
  top: calc(72px + env(safe-area-inset-top, 0px) + 0.35rem);
  padding: 1rem 1rem 1.25rem;
  border-radius: 22px;
  background:
    linear-gradient(180deg, rgba(255, 255, 255, 0.96), rgba(244, 250, 249, 0.96));
  border: 1px solid rgba(13, 148, 136, 0.12);
  box-shadow: 0 24px 48px rgba(15, 54, 61, 0.16);
}

.mobile-label {
  font-size: 0.7rem;
  font-weight: 700;
  letter-spacing: 0.12em;
  text-transform: uppercase;
  color: rgba(11, 31, 42, 0.45);
  margin-bottom: 0.55rem;
  padding-inline: 0.35rem;
}

.mobile-link {
  appearance: none;
  width: 100%;
  border: 0;
  background: transparent;
  display: flex;
  align-items: center;
  justify-content: space-between;
  gap: 0.75rem;
  text-align: left;
  padding: 0.95rem 0.75rem;
  border-radius: 14px;
  font: inherit;
  font-size: 1.05rem;
  font-weight: 700;
  color: #0b1f2a;
  cursor: pointer;
}

.mobile-link.is-active,
.mobile-link:hover {
  background: rgba(13, 148, 136, 0.08);
  color: #0f766e;
}

.mobile-cta {
  display: flex;
  align-items: center;
  justify-content: center;
  margin-top: 0.85rem;
  min-height: 48px;
  border-radius: 14px;
  font-weight: 700;
  color: #fff;
  background: linear-gradient(135deg, #0d9488, #0369a1);
  box-shadow: 0 12px 24px rgba(13, 148, 136, 0.28);
}

.drawer-enter-active,
.drawer-leave-active {
  transition: opacity 0.22s ease;
}

.drawer-enter-active .mobile-panel,
.drawer-leave-active .mobile-panel {
  transition: transform 0.28s var(--sphila-ease), opacity 0.28s ease;
}

.drawer-enter-from,
.drawer-leave-to {
  opacity: 0;
}

.drawer-enter-from .mobile-panel,
.drawer-leave-to .mobile-panel {
  opacity: 0;
  transform: translateY(-10px);
}

@media (max-width: 1263px) {
  .nav-inner {
    grid-template-columns: 1fr auto;
  }
}

@media (prefers-reduced-motion: reduce) {
  .cta-btn,
  .menu-bar,
  .drawer-enter-active,
  .drawer-leave-active,
  .drawer-enter-active .mobile-panel,
  .drawer-leave-active .mobile-panel {
    transition: none;
  }
}
</style>
