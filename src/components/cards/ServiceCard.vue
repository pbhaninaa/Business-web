<script setup lang="ts">
defineProps<{
  icon: string
  name: string
  description: string
  meta?: string
}>()
</script>

<template>
  <v-card class="service-card h-100 pa-5" variant="flat">
    <v-avatar color="primary" variant="tonal" class="mb-4">
      <v-icon :icon="icon" />
    </v-avatar>
    <div class="text-subtitle-1 font-weight-bold mb-2">{{ name }}</div>
    <div v-if="meta" class="text-caption text-medium-emphasis mb-2">{{ meta }}</div>
    <p class="text-body-2 text-medium-emphasis mb-0">{{ description }}</p>
  </v-card>
</template>

<style scoped>
.service-card {
  border: 1px solid rgba(148, 163, 184, 0.22);
}
</style>
