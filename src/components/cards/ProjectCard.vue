<script setup lang="ts">
defineProps<{
  title: string
  summary: string
  image: string
  meta?: string
}>()
</script>

<template>
  <v-card class="project-card h-100" variant="flat">
    <v-img :src="image" height="180" cover />
    <v-card-text class="pa-5">
      <div v-if="meta" class="text-caption text-primary font-weight-bold mb-2">{{ meta }}</div>
      <div class="text-h6 font-weight-bold mb-2">{{ title }}</div>
      <p class="text-body-2 text-medium-emphasis mb-0">{{ summary }}</p>
    </v-card-text>
  </v-card>
</template>

<style scoped>
.project-card {
  border: 1px solid rgba(148, 163, 184, 0.22);
  overflow: hidden;
}
</style>
