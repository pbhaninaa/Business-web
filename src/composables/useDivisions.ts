import { computed } from 'vue'
import {
  getAllEnabledServices,
  getDivisionByKey,
  getDivisionBySlug,
  getEnabledDivisions,
  getEnabledPlatforms,
  isDivisionEnabled,
} from '@/config'
import type { DivisionKey } from '@/config/features'
import { gallery, news, projects, testimonials, vacancies } from '@/config/content'

/** Content filters that automatically respect enabled divisions. */
export function useDivisions() {
  const enabledDivisions = computed(() => getEnabledDivisions())
  const enabledServices = computed(() => getAllEnabledServices())
  const enabledPlatforms = computed(() => getEnabledPlatforms())

  const enabledProjects = computed(() =>
    projects.filter((p) => isDivisionEnabled(p.divisionKey)),
  )

  const enabledTestimonials = computed(() =>
    testimonials.filter((t) => !t.divisionKey || isDivisionEnabled(t.divisionKey)),
  )

  const enabledNews = computed(() =>
    news.filter((n) => !n.divisionKey || isDivisionEnabled(n.divisionKey)),
  )

  const enabledVacancies = computed(() =>
    vacancies.filter((v) => isDivisionEnabled(v.divisionKey)),
  )

  const enabledGallery = computed(() =>
    gallery.filter((g) => isDivisionEnabled(g.divisionKey)),
  )

  function divisionEnabled(key: DivisionKey) {
    return isDivisionEnabled(key)
  }

  return {
    enabledDivisions,
    enabledServices,
    enabledPlatforms,
    enabledProjects,
    enabledTestimonials,
    enabledNews,
    enabledVacancies,
    enabledGallery,
    divisionEnabled,
    getDivisionBySlug,
    getDivisionByKey,
  }
}
