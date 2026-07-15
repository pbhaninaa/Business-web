<script setup lang="ts">
defineProps<{
  title: string
  image: string
  type: string
}>()
</script>

<template>
  <div class="gallery-card">
    <img :src="image" :alt="title" loading="lazy" />
    <div class="overlay">
      <div class="text-caption text-uppercase">{{ type }}</div>
      <div class="font-weight-bold">{{ title }}</div>
    </div>
  </div>
</template>

<style scoped>
.gallery-card {
  position: relative;
  overflow: hidden;
  border-radius: 18px;
  min-height: 220px;
}

.gallery-card img {
  width: 100%;
  height: 100%;
  object-fit: cover;
  display: block;
  min-height: 220px;
}

.overlay {
  position: absolute;
  inset: auto 0 0 0;
  padding: 1rem;
  color: #fff;
  background: linear-gradient(180deg, transparent, rgba(15, 23, 42, 0.8));
}
</style>
