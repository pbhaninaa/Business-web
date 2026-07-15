<script setup lang="ts">
import type { HostedPlatform } from '@/config/platforms'

defineProps<{
  platform: HostedPlatform
}>()
</script>

<template>
  <v-card class="platform-card h-100 d-flex flex-column" variant="flat" border>
    <v-card-text class="pa-6 flex-grow-1 d-flex flex-column">
      <div class="d-flex align-start justify-space-between ga-3 mb-4">
        <div class="d-flex align-center ga-3 min-w-0">
          <v-avatar color="primary" variant="tonal" size="48">
            <v-icon :icon="platform.icon" size="24" />
          </v-avatar>
          <div class="min-w-0">
            <div class="text-h6 font-weight-bold text-truncate">{{ platform.name }}</div>
            <div class="text-caption text-medium-emphasis">{{ platform.category }}</div>
          </div>
        </div>
        <v-chip size="small" color="success" variant="tonal">Live</v-chip>
      </div>

      <p class="text-body-2 text-medium-emphasis flex-grow-1 mb-5">
        {{ platform.description }}
      </p>

      <div class="d-flex justify-end">
        <v-btn
          :href="platform.url"
          target="_blank"
          rel="noopener noreferrer"
          color="primary"
          append-icon="mdi-open-in-new"
          class="platform-btn"
        >
          Visit platform
        </v-btn>
      </div>
    </v-card-text>
  </v-card>
</template>

<style scoped>
.platform-card {
  transition: transform 0.18s ease, border-color 0.18s ease;
}

.platform-card:hover {
  transform: translateY(-3px);
  border-color: rgba(var(--v-theme-primary), 0.4) !important;
}

.platform-btn {
  max-width: 180px;
}
</style>
