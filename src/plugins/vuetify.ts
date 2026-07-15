import { createVuetify } from 'vuetify'
import { aliases, mdi } from 'vuetify/iconsets/mdi'
import { company } from '@/config/company'

export function createVuetifyPlugin() {
  return createVuetify({
    theme: {
      defaultTheme: 'light',
      themes: {
        light: {
          dark: false,
          colors: {
            background: '#eef6f4',
            surface: '#ffffff',
            'surface-variant': '#f3faf8',
            'on-background': '#0b1f2a',
            'on-surface': '#0b1f2a',
            primary: company.colors.primary,
            'on-primary': '#ffffff',
            secondary: company.colors.secondary,
            'on-secondary': '#ffffff',
            accent: company.colors.accent,
            error: '#dc2626',
            'on-error': '#ffffff',
            info: '#0284c7',
            success: '#059669',
            warning: '#d97706',
          },
        },
        dark: {
          dark: true,
          colors: {
            background: '#0b1418',
            surface: '#122024',
            'surface-variant': '#16262b',
            'on-background': '#e8eef3',
            'on-surface': '#e8eef3',
            primary: '#5eead4',
            'on-primary': '#042f2e',
            secondary: '#7dd3fc',
            'on-secondary': '#0c4a6e',
            accent: '#67e8f9',
            error: '#ef5350',
            'on-error': '#ffffff',
            info: '#38bdf8',
            success: '#34d399',
            warning: '#fbbf24',
          },
        },
      },
    },
    icons: {
      defaultSet: 'mdi',
      aliases,
      sets: { mdi },
    },
    defaults: {
      VBtn: { rounded: 'lg', elevation: 0 },
      VCard: { rounded: 'xl', elevation: 0 },
      VTextField: { variant: 'outlined', density: 'comfortable' },
      VTextarea: { variant: 'outlined', density: 'comfortable' },
      VSelect: { variant: 'outlined', density: 'comfortable' },
      VFileInput: { variant: 'outlined', density: 'comfortable' },
    },
  })
}
