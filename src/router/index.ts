import { createRouter, createWebHistory } from 'vue-router'
import { getEnabledDivisions, getDivisionBySlug } from '@/config'
import { company } from '@/config/company'

const router = createRouter({
  history: createWebHistory(import.meta.env.BASE_URL),
  scrollBehavior(to) {
    if (to.hash) return { el: to.hash, behavior: 'smooth' }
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
            description: `About ${company.legalName} — diversified operations across security, systems, hospitality and defence.`,
          },
        },
        {
          path: 'services',
          name: 'services',
          component: () => import('@/views/ServicesView.vue'),
          meta: {
            title: 'Services',
            description: 'Browse SPHILA Group services across enabled divisions.',
          },
        },
        {
          path: 'projects',
          name: 'projects',
          component: () => import('@/views/ProjectsView.vue'),
          meta: {
            title: 'Projects',
            description: 'Featured SPHILA Group projects and delivery highlights.',
          },
        },
        {
          path: 'gallery',
          name: 'gallery',
          component: () => import('@/views/GalleryView.vue'),
          meta: {
            title: 'Gallery',
            description: 'Gallery of SPHILA Group projects, events and operations.',
          },
        },
        {
          path: 'careers',
          name: 'careers',
          component: () => import('@/views/CareersView.vue'),
          meta: {
            title: 'Careers',
            description: 'Join SPHILA Group — vacancies across our divisions.',
          },
        },
        {
          path: 'news',
          name: 'news',
          component: () => import('@/views/NewsView.vue'),
          meta: {
            title: 'News',
            description: 'News and insights from SPHILA Group.',
          },
        },
        {
          path: 'contact',
          name: 'contact',
          component: () => import('@/views/ContactView.vue'),
          meta: {
            title: 'Contact',
            description: 'Contact SPHILA Group — phone, email, WhatsApp and map.',
          },
        },
        {
          path: 'quote',
          name: 'quote',
          component: () => import('@/views/QuoteView.vue'),
          meta: {
            title: 'Request Quote',
            description: 'Request a quote from SPHILA Group for your required division and service.',
          },
        },
        {
          path: 'search',
          name: 'search',
          component: () => import('@/views/SearchView.vue'),
          meta: {
            title: 'Search',
            description: 'Search SPHILA Group pages, services and news.',
          },
        },
        {
          path: 'portal',
          name: 'portal',
          component: () => import('@/views/PortalView.vue'),
          meta: {
            title: 'Client Portal',
            description: 'SPHILA client portal access.',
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

/** Optional sitemap helper for debugging / future SEO tooling. */
export function getSitemapPaths() {
  const staticPaths = ['/', '/about', '/services', '/projects', '/gallery', '/careers', '/news', '/contact', '/quote', '/search', '/portal']
  const divisionPaths = getEnabledDivisions().map((d) => `/divisions/${d.slug}`)
  return [...staticPaths, ...divisionPaths]
}

export default router
