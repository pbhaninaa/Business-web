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
      includeAssets: ['favicon.svg'],
      manifest: {
        name: 'SPHILA Group (Pty) Ltd',
        short_name: 'SPHILA',
        description: 'SPHILA Group — Security, Systems, Stay & Defence',
        theme_color: '#0d9488',
        background_color: '#f1f5f9',
        display: 'standalone',
        start_url: base,
        icons: [
          {
            src: 'favicon.svg',
            sizes: 'any',
            type: 'image/svg+xml',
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
