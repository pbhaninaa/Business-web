import { createRouter, createWebHistory } from 'vue-router'
import { getEnabledDivisions, getDivisionBySlug } from '@/config'
import { company } from '@/config/company'

const router = createRouter({
  history: createWebHistory(import.meta.env.BASE_URL),
  scrollBehavior() {
    return { top: 0 }
  },
  routes: [
    {
      path: '/',
      component: () => import('@/layouts/DefaultLayout.vue'),
      children: [
        {
          path: '',
          name: 'home',
          component: () => import('@/views/HomeView.vue'),
          meta: {
            title: 'Home',
            description: company.description,
          },
        },
        {
          path: 'about',
          name: 'about',
          component: () => import('@/views/AboutView.vue'),
          meta: {
            title: 'About',
            description: `About ${company.legalName} — SPHILA Systems platforms for African businesses.`,
          },
        },
        {
          path: 'platforms',
          name: 'platforms',
          component: () => import('@/views/PlatformsView.vue'),
          meta: {
            title: 'Platforms',
            description:
              'Live SPHILA Systems platforms — MarketPlace, ServiceHub, LendHand and ProductStore.',
          },
        },
        {
          path: 'contact',
          name: 'contact',
          component: () => import('@/views/ContactView.vue'),
          meta: {
            title: 'Contact',
            description: 'Contact SPHILA Group by email.',
          },
        },
        {
          path: 'divisions',
          name: 'divisions',
          component: () => import('@/views/DivisionsView.vue'),
          meta: {
            title: 'Divisions',
            description: 'All SPHILA Group divisions.',
          },
        },
        {
          path: 'divisions/:slug',
          name: 'division',
          component: () => import('@/views/DivisionView.vue'),
          beforeEnter(to) {
            const slug = String(to.params.slug || '')
            const division = getDivisionBySlug(slug)
            if (!division) return { name: 'home' }
            return true
          },
          meta: {
            title: 'Division',
            description: 'SPHILA Group division landing page.',
          },
        },
        // Retired stub pages — keep old URLs from breaking
        { path: 'services', redirect: '/divisions/systems' },
        { path: 'projects', redirect: '/' },
        { path: 'gallery', redirect: '/' },
        { path: 'careers', redirect: '/contact' },
        { path: 'news', redirect: '/' },
        { path: 'quote', redirect: '/contact' },
        { path: 'search', redirect: '/' },
        { path: 'portal', redirect: '/' },
      ],
    },
    {
      path: '/:pathMatch(.*)*',
      name: 'not-found',
      component: () => import('@/views/NotFoundView.vue'),
      meta: { title: 'Not Found', description: 'Page not found.' },
    },
  ],
})

router.beforeEach((to) => {
  if (to.name === 'division') {
    const division = getDivisionBySlug(String(to.params.slug || ''))
    if (division) {
      to.meta.title = division.name
      to.meta.description = division.description
    }
  }
  return true
})

export function getSitemapPaths() {
  const staticPaths = ['/', '/about', '/platforms', '/contact']
  const divisionPaths = getEnabledDivisions().map((d) => `/divisions/${d.slug}`)
  return [...staticPaths, ...divisionPaths]
}

export default router
