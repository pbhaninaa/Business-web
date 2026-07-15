<script setup lang="ts">
import { onMounted, onBeforeUnmount, ref, watch } from 'vue'
import { useRoute } from 'vue-router'
import { company } from '@/config/company'
import { actionNav, primaryNav } from '@/config/navigation'
import { useThemeStore } from '@/stores/theme'

const route = useRoute()
const themeStore = useThemeStore()

const mobileOpen = ref(false)
const scrolled = ref(false)

function onScroll() {
  scrolled.value = window.scrollY > 8
}

function isActive(item: { to: string; exact?: boolean }) {
  if (item.to.includes('#')) {
    const [path, hash] = item.to.split('#')
    return route.path === (path || '/') && route.hash === `#${hash}`
  }
  if (item.exact) return route.path === item.to
  return route.path === item.to || route.path.startsWith(`${item.to}/`)
}

watch(
  () => route.fullPath,
  () => {
    mobileOpen.value = false
  },
)

onMounted(() => {
  window.addEventListener('scroll', onScroll, { passive: true })
  onScroll()
})

onBeforeUnmount(() => {
  window.removeEventListener('scroll', onScroll)
})
</script>

<template>
  <header class="app-nav" :class="{ 'app-nav--scrolled': scrolled }">
    <div class="container-pad nav-inner">
      <RouterLink to="/" class="brand" aria-label="SPHILA Group home">
        <span class="brand-mark">SG</span>
        <span class="brand-text">
          <strong>{{ company.shortName }}</strong>
          <small>Group (Pty) Ltd</small>
        </span>
      </RouterLink>

      <nav class="nav-links d-none d-lg-flex" aria-label="Primary">
        <RouterLink
          v-for="item in primaryNav"
          :key="item.to"
          class="nav-link"
          :to="item.to"
          :class="{ 'router-link-active': isActive(item) }"
        >
          {{ item.label }}
        </RouterLink>
      </nav>

      <div class="nav-actions d-none d-lg-flex">
        <v-btn icon variant="text" :aria-label="themeStore.mode === 'light' ? 'Switch to dark mode' : 'Switch to light mode'" @click="themeStore.toggle()">
          <v-icon :icon="themeStore.mode === 'light' ? 'mdi-weather-night' : 'mdi-white-balance-sunny'" />
        </v-btn>
        <v-btn
          v-for="item in actionNav"
          :key="item.to"
          :to="item.to"
          :color="item.cta ? 'primary' : undefined"
          :variant="item.cta ? 'flat' : 'outlined'"
          size="small"
        >
          {{ item.label }}
        </v-btn>
      </div>

      <div class="d-flex d-lg-none align-center ga-1">
        <v-btn icon variant="text" @click="themeStore.toggle()">
          <v-icon :icon="themeStore.mode === 'light' ? 'mdi-weather-night' : 'mdi-white-balance-sunny'" />
        </v-btn>
        <v-btn icon variant="text" aria-label="Open menu" @click="mobileOpen = !mobileOpen">
          <v-icon :icon="mobileOpen ? 'mdi-close' : 'mdi-menu'" />
        </v-btn>
      </div>
    </div>

    <div v-show="mobileOpen" class="mobile-panel d-lg-none">
      <div class="container-pad py-4">
        <RouterLink
          v-for="item in primaryNav"
          :key="item.to"
          class="mobile-link"
          :to="item.to"
        >
          {{ item.label }}
        </RouterLink>
        <div class="d-flex flex-column ga-2 mt-4">
          <v-btn
            v-for="item in actionNav"
            :key="item.to"
            :to="item.to"
            :color="item.cta ? 'primary' : undefined"
            :variant="item.cta ? 'flat' : 'outlined'"
            block
          >
            {{ item.label }}
          </v-btn>
        </div>
      </div>
    </div>
  </header>
</template>

<style scoped>
.app-nav {
  position: sticky;
  top: 0;
  z-index: 100;
  backdrop-filter: blur(16px);
  background: rgba(var(--v-theme-surface), 0.82);
  border-bottom: 1px solid transparent;
  transition: border-color 0.2s ease, box-shadow 0.2s ease;
}

.app-nav--scrolled {
  border-bottom-color: rgba(148, 163, 184, 0.25);
  box-shadow: 0 10px 30px rgba(15, 23, 42, 0.06);
}

.nav-inner {
  min-height: 72px;
  display: flex;
  align-items: center;
  gap: 1rem;
}

.brand {
  display: flex;
  align-items: center;
  gap: 0.75rem;
  color: inherit;
  flex-shrink: 0;
}

.brand-mark {
  width: 42px;
  height: 42px;
  border-radius: 14px;
  display: grid;
  place-items: center;
  background: linear-gradient(135deg, rgb(var(--v-theme-primary)), rgb(var(--v-theme-secondary)));
  color: white;
  font-weight: 800;
  letter-spacing: 0.02em;
}

.brand-text {
  display: flex;
  flex-direction: column;
  line-height: 1.1;
}

.brand-text strong {
  font-size: 0.95rem;
}

.brand-text small {
  font-size: 0.7rem;
  opacity: 0.65;
}

.nav-links {
  align-items: center;
  gap: 0.35rem;
  margin-left: 1rem;
  flex: 1;
}

.nav-link {
  color: inherit;
  opacity: 0.78;
  font-size: 0.88rem;
  font-weight: 600;
  padding: 0.45rem 0.7rem;
  border-radius: 10px;
  background: transparent;
}

.nav-link:hover,
.nav-link.router-link-active,
.nav-link.router-link-exact-active {
  opacity: 1;
  background: rgba(var(--v-theme-primary), 0.08);
  color: rgb(var(--v-theme-primary));
}

.nav-actions {
  align-items: center;
  gap: 0.5rem;
}

.mobile-panel {
  border-top: 1px solid rgba(148, 163, 184, 0.2);
  background: rgb(var(--v-theme-surface));
}

.mobile-link {
  display: block;
  padding: 0.7rem 0;
  color: inherit;
  font-weight: 600;
  border-bottom: 1px solid rgba(148, 163, 184, 0.12);
}
</style>
