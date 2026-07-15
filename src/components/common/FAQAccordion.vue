<script setup lang="ts">
defineProps<{
  items: { question: string; answer: string }[]
}>()
</script>

<template>
  <v-expansion-panels variant="accordion" class="faq">
    <v-expansion-panel v-for="(item, i) in items" :key="i" :title="item.question" :text="item.answer" />
  </v-expansion-panels>
</template>
