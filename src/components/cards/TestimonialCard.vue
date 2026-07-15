<script setup lang="ts">
defineProps<{
  quote: string
  author: string
  role: string
}>()
</script>

<template>
  <v-card class="testimonial h-100 pa-6" variant="flat">
    <v-icon icon="mdi-format-quote-open" color="primary" class="mb-3" />
    <p class="text-body-1 mb-6">“{{ quote }}”</p>
    <div class="font-weight-bold">{{ author }}</div>
    <div class="text-caption text-medium-emphasis">{{ role }}</div>
  </v-card>
</template>

<style scoped>
.testimonial {
  border: 1px solid rgba(148, 163, 184, 0.22);
}
</style>
