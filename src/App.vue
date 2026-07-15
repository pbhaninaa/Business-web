<script setup lang="ts">
import { watch } from 'vue'
import { useTheme } from 'vuetify'
import { useThemeStore } from '@/stores/theme'
import { useSeo } from '@/composables/useSeo'

const theme = useTheme()
const themeStore = useThemeStore()

useSeo()

watch(
  () => themeStore.mode,
  (mode) => {
    theme.global.name.value = mode
  },
  { immediate: true },
)
</script>

<template>
  <v-app>
    <RouterView />
  </v-app>
</template>
