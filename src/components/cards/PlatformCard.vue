<script setup lang="ts">
import type { HostedPlatform } from '@/config/platforms'

defineProps<{
  platform: HostedPlatform
}>()
</script>

<template>
  <v-card class="platform-card h-100 d-flex flex-column" variant="flat" border>
    <v-card-text class="platform-body flex-grow-1 d-flex flex-column">
      <div class="platform-head mb-4">
        <div class="d-flex align-center ga-3 min-w-0">
          <v-avatar color="primary" variant="tonal" size="44" class="flex-shrink-0">
            <v-icon :icon="platform.icon" size="22" />
          </v-avatar>
          <div class="min-w-0">
            <div class="platform-name font-weight-bold">{{ platform.name }}</div>
            <div class="text-caption text-medium-emphasis">{{ platform.category }}</div>
          </div>
        </div>
        <v-chip size="small" color="success" variant="tonal" class="flex-shrink-0">Live</v-chip>
      </div>

      <p class="text-body-2 text-medium-emphasis flex-grow-1 mb-5">
        {{ platform.description }}
      </p>

      <v-btn
        :href="platform.url"
        target="_blank"
        rel="noopener noreferrer"
        color="primary"
        append-icon="mdi-open-in-new"
        class="platform-btn"
        block
      >
        Visit platform
      </v-btn>
    </v-card-text>
  </v-card>
</template>

<style scoped>
.platform-card {
  transition: transform 0.18s ease, border-color 0.18s ease;
}

.platform-body {
  padding: 1.25rem !important;
}

@media (min-width: 600px) {
  .platform-body {
    padding: 1.5rem !important;
  }
}

.platform-head {
  display: flex;
  align-items: flex-start;
  justify-content: space-between;
  gap: 0.75rem;
}

.platform-name {
  font-size: 1.05rem;
  line-height: 1.3;
  overflow-wrap: anywhere;
}

@media (hover: hover) {
  .platform-card:hover {
    transform: translateY(-3px);
    border-color: rgba(var(--v-theme-primary), 0.4) !important;
  }
}

@media (min-width: 600px) {
  .platform-btn {
    max-width: 200px;
    margin-left: auto;
  }
}
</style>
