import { defineConfig } from 'vite'
import vue from '@vitejs/plugin-vue'
import vuetify from 'vite-plugin-vuetify'
import { VitePWA } from 'vite-plugin-pwa'
import { fileURLToPath, URL } from 'node:url'

// Custom domain: https://www.sphilagroup.com
// Project Pages fallback stays at https://pbhaninaa.github.io/Business-web/
const base =
  process.env.DEPLOY_ENV === 'gh-pages' && process.env.PAGES_BASE === 'project'
    ? '/Business-web/'
    : '/'

export default defineConfig({
  base,
  plugins: [
    vue(),
    vuetify({ autoImport: true }),
    VitePWA({
      registerType: 'autoUpdate',
      includeAssets: ['favicon.png', 'logo.png', 'apple-touch-icon.png'],
      manifest: {
        name: 'SPHILA Group (Pty) Ltd',
        short_name: 'SPHILA',
        description: 'SPHILA Group — software platforms that power African business operations',
        theme_color: '#0d9488',
        background_color: '#e8e8e8',
        display: 'standalone',
        start_url: base,
        icons: [
          {
            src: 'icon-192.png',
            sizes: '192x192',
            type: 'image/png',
            purpose: 'any',
          },
          {
            src: 'icon-512.png',
            sizes: '512x512',
            type: 'image/png',
            purpose: 'any maskable',
          },
        ],
      },
    }),
  ],
  resolve: {
    alias: {
      '@': fileURLToPath(new URL('./src', import.meta.url)),
    },
  },
})
