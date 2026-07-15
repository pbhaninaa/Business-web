<script setup lang="ts">
import type { DivisionDefinition } from '@/config/divisions'

defineProps<{
  division: DivisionDefinition
}>()
</script>

<template>
  <v-card class="div-card h-100" variant="flat">
    <div class="media" :style="{ backgroundImage: `url(${division.featuredImage})` }" />
    <v-card-text class="pa-6">
      <div class="d-flex align-center ga-3 mb-3">
        <v-avatar color="primary" variant="tonal">
          <v-icon :icon="division.icon" />
        </v-avatar>
        <div>
          <div class="text-h6 font-weight-bold">{{ division.name }}</div>
          <div class="text-caption text-medium-emphasis">{{ division.shortName }}</div>
        </div>
      </div>
      <p class="text-body-2 text-medium-emphasis mb-5">{{ division.description }}</p>
      <v-btn :to="`/divisions/${division.slug}`" color="primary" variant="tonal">
        Explore division
      </v-btn>
    </v-card-text>
  </v-card>
</template>

<style scoped>
.div-card {
  overflow: hidden;
  border: 1px solid rgba(148, 163, 184, 0.22);
  transition: transform 0.18s ease, border-color 0.18s ease;
}

.div-card:hover {
  transform: translateY(-3px);
  border-color: rgba(var(--v-theme-primary), 0.4);
}

.media {
  height: 160px;
  background-size: cover;
  background-position: center;
}
</style>
