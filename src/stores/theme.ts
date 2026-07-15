import { defineStore } from 'pinia'

const STORAGE_KEY = 'sphila_ui_theme'

export type ThemeMode = 'light' | 'dark'

export const useThemeStore = defineStore('theme', {
  state: () => ({
    mode: 'light' as ThemeMode,
  }),
  actions: {
    hydrate() {
      const saved = localStorage.getItem(STORAGE_KEY)
      if (saved === 'light' || saved === 'dark') {
        this.mode = saved
      }
      document.documentElement.setAttribute('data-theme', this.mode)
      document.documentElement.style.colorScheme = this.mode
    },
    toggle() {
      this.setMode(this.mode === 'light' ? 'dark' : 'light')
    },
    setMode(mode: ThemeMode) {
      this.mode = mode
      localStorage.setItem(STORAGE_KEY, mode)
      document.documentElement.setAttribute('data-theme', this.mode)
      document.documentElement.style.colorScheme = this.mode
    },
  },
})
