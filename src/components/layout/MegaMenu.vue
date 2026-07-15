<script setup lang="ts">
import { useDivisions } from '@/composables/useDivisions'

defineEmits<{ navigate: [] }>()

const { enabledDivisions } = useDivisions()
</script>

<template>
  <div class="mega" role="menu">
    <div class="mega-grid">
      <RouterLink
        v-for="d in enabledDivisions"
        :key="d.key"
        class="mega-card"
        :to="`/divisions/${d.slug}`"
        @click="$emit('navigate')"
      >
        <div class="mega-media" :style="{ backgroundImage: `url(${d.featuredImage})` }" />
        <div class="mega-body">
          <div class="d-flex align-center ga-2 mb-2">
            <v-avatar size="36" color="primary" variant="tonal">
              <v-icon :icon="d.icon" size="20" />
            </v-avatar>
            <div>
              <div class="text-subtitle-2 font-weight-bold">{{ d.name }}</div>
              <div class="text-caption text-medium-emphasis">{{ d.shortName }}</div>
            </div>
          </div>
          <p class="text-body-2 text-medium-emphasis mb-3">{{ d.description }}</p>
          <ul class="service-list">
            <li v-for="s in d.services.slice(0, 4)" :key="s.id">{{ s.name }}</li>
          </ul>
          <v-btn size="small" color="primary" variant="tonal" class="mt-3">
            Explore {{ d.shortName }}
          </v-btn>
        </div>
      </RouterLink>
    </div>
  </div>
</template>

<style scoped>
.mega {
  position: absolute;
  left: 50%;
  transform: translateX(-35%);
  top: calc(100% + 8px);
  width: min(980px, 80vw);
  padding: 1rem;
  border-radius: 20px;
  background: rgb(var(--v-theme-surface));
  border: 1px solid rgba(148, 163, 184, 0.25);
  box-shadow: 0 24px 60px rgba(15, 23, 42, 0.16);
}

.mega-grid {
  display: grid;
  grid-template-columns: repeat(auto-fit, minmax(260px, 1fr));
  gap: 0.85rem;
}

.mega-card {
  display: block;
  overflow: hidden;
  border-radius: 16px;
  border: 1px solid rgba(148, 163, 184, 0.2);
  color: inherit;
  background: rgba(var(--v-theme-surface-variant), 0.55);
  transition: transform 0.18s ease, border-color 0.18s ease;
}

.mega-card:hover {
  transform: translateY(-2px);
  border-color: rgba(var(--v-theme-primary), 0.45);
}

.mega-media {
  height: 110px;
  background-size: cover;
  background-position: center;
}

.mega-body {
  padding: 0.9rem;
}

.service-list {
  margin: 0;
  padding-left: 1.1rem;
  color: rgba(var(--v-theme-on-surface), 0.72);
  font-size: 0.82rem;
}
</style>
