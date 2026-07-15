<script setup lang="ts">
import { computed, onMounted, onBeforeUnmount, ref, watch } from 'vue'
import { useRoute, useRouter } from 'vue-router'
import { company } from '@/config/company'
import { actionNav, primaryNav } from '@/config/navigation'
import { useDivisions } from '@/composables/useDivisions'
import { useThemeStore } from '@/stores/theme'
import MegaMenu from './MegaMenu.vue'

const route = useRoute()
const router = useRouter()
const themeStore = useThemeStore()
const { enabledDivisions } = useDivisions()

const mobileOpen = ref(false)
const megaOpen = ref(false)
const searchQuery = ref('')
const scrolled = ref(false)

const showDivisions = computed(() => enabledDivisions.value.length > 0)

function onScroll() {
  scrolled.value = window.scrollY > 8
}

function goSearch() {
  const q = searchQuery.value.trim()
  if (!q) return
  router.push({ name: 'search', query: { q } })
  mobileOpen.value = false
  searchQuery.value = ''
}

watch(
  () => route.fullPath,
  () => {
    mobileOpen.value = false
    megaOpen.value = false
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
  <header
    class="app-nav"
    :class="{ 'app-nav--scrolled': scrolled }"
  >
    <div class="container-pad nav-inner">
      <RouterLink to="/" class="brand" aria-label="SPHILA Group home">
        <span class="brand-mark">SG</span>
        <span class="brand-text">
          <strong>{{ company.shortName }}</strong>
          <small>Group (Pty) Ltd</small>
        </span>
      </RouterLink>

      <nav class="nav-links d-none d-lg-flex" aria-label="Primary">
        <template v-for="item in primaryNav" :key="item.to">
          <RouterLink
            v-if="item.label !== 'Services' || showDivisions"
            class="nav-link"
            :to="item.to"
            :class="{ 'router-link-active': item.exact ? route.path === item.to : route.path.startsWith(item.to) && item.to !== '/' }"
          >
            {{ item.label }}
          </RouterLink>
          <div
            v-if="item.label === 'About' && showDivisions"
            class="mega-wrap"
            @mouseenter="megaOpen = true"
            @mouseleave="megaOpen = false"
          >
            <button
              class="nav-link nav-btn"
              type="button"
              :aria-expanded="megaOpen ? 'true' : 'false'"
              @click="megaOpen = !megaOpen"
            >
              Divisions
              <v-icon size="16" icon="mdi-chevron-down" />
            </button>
            <MegaMenu v-show="megaOpen" @navigate="megaOpen = false" />
          </div>
        </template>
      </nav>

      <div class="nav-actions d-none d-lg-flex">
        <v-text-field
          v-model="searchQuery"
          density="compact"
          hide-details
          placeholder="Search"
          prepend-inner-icon="mdi-magnify"
          class="search-field"
          @keyup.enter="goSearch"
        />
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
        <v-text-field
          v-model="searchQuery"
          hide-details
          placeholder="Search"
          prepend-inner-icon="mdi-magnify"
          class="mb-3"
          @keyup.enter="goSearch"
        />
        <RouterLink
          v-for="item in primaryNav"
          :key="item.to"
          class="mobile-link"
          :to="item.to"
        >
          {{ item.label }}
        </RouterLink>
        <template v-if="showDivisions">
          <div class="text-caption text-medium-emphasis mt-3 mb-1">Divisions</div>
          <RouterLink
            v-for="d in enabledDivisions"
            :key="d.key"
            class="mobile-link"
            :to="`/divisions/${d.slug}`"
          >
            {{ d.name }}
          </RouterLink>
        </template>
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

.nav-link,
.nav-btn {
  color: inherit;
  opacity: 0.78;
  font-size: 0.88rem;
  font-weight: 600;
  padding: 0.45rem 0.7rem;
  border-radius: 10px;
  background: transparent;
  border: 0;
  cursor: pointer;
}

.nav-link:hover,
.nav-btn:hover,
.nav-link.router-link-active,
.nav-link.router-link-exact-active {
  opacity: 1;
  background: rgba(var(--v-theme-primary), 0.08);
  color: rgb(var(--v-theme-primary));
}

.mega-wrap {
  position: relative;
}

.nav-actions {
  align-items: center;
  gap: 0.5rem;
}

.search-field {
  width: 160px;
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
