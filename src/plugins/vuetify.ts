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
            background: '#f1f5f9',
            surface: '#ffffff',
            'surface-variant': '#f8fafc',
            'on-background': '#0f172a',
            'on-surface': '#0f172a',
            primary: company.colors.primary,
            'on-primary': '#ffffff',
            secondary: company.colors.secondary,
            'on-secondary': '#ffffff',
            accent: company.colors.accent,
            error: '#dc2626',
            'on-error': '#ffffff',
            info: '#2563eb',
            success: '#059669',
            warning: '#d97706',
          },
        },
        dark: {
          dark: true,
          colors: {
            background: '#121212',
            surface: '#1e1e1e',
            'surface-variant': '#181818',
            'on-background': '#ffffff',
            'on-surface': '#ffffff',
            primary: '#90caf9',
            'on-primary': '#121212',
            secondary: '#ce93d8',
            'on-secondary': '#121212',
            accent: '#b39ddb',
            error: '#ef5350',
            'on-error': '#ffffff',
            info: '#64b5f6',
            success: '#81c784',
            warning: '#ffb74d',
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
