export default {
  // GitHub Pages is static hosting, so we generate static output in CI.
  ssr: true,
  target: 'static',

  router: {
    // Repo: https://github.com/pbhaninaa/Business-web
    // Pages site lives under /Business-web/
    base: process.env.DEPLOY_ENV === 'gh-pages' ? '/Business-web/' : '/'
  },

  generate: {
    // GitHub Pages can publish from /docs on main branch.
    dir: 'docs',
    fallback: true
  },

  experimental: {
    // Required for Nuxt 2 + modules that depend on @nuxt/kit (Nuxt 3 kit).
    // Nuxt 2 doesn't define `options.experimental` by default, and @nuxt/kit reads it.
    enforceModuleCompatibility: false
  },

  head: {
    titleTemplate: '%s · TownRise Holdings',
    title: 'TownRise Holdings (Pty) Ltd',
    htmlAttrs: { lang: 'en-ZA' },
    meta: [
      { charset: 'utf-8' },
      { name: 'viewport', content: 'width=device-width, initial-scale=1' },
      {
        hid: 'description',
        name: 'description',
        content:
          'TownRise Holdings (Pty) Ltd is a diversified South African group delivering security, hospitality, technology and digital platforms.'
      },
      { hid: 'og:type', property: 'og:type', content: 'website' },
      { hid: 'og:site_name', property: 'og:site_name', content: 'TownRise Holdings' },
      { hid: 'og:title', property: 'og:title', content: 'TownRise Holdings (Pty) Ltd' },
      {
        hid: 'og:description',
        property: 'og:description',
        content:
          'Building Businesses. Empowering Communities. Creating Growth.'
      },
      { hid: 'theme-color', name: 'theme-color', content: '#0B1630' }
    ],
    link: [
      { rel: 'icon', type: 'image/svg+xml', href: '/favicon.svg' }
    ]
  },

  css: ['~/assets/css/main.css'],

  components: true,

  buildModules: ['@nuxtjs/tailwindcss'],

  eslint: {
    fix: false
  },

  tailwindcss: {
    viewer: false
  },

  plugins: ['~/plugins/motion.client.js'],

  build: {
    transpile: []
  }
}

