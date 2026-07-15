import { watch } from 'vue'
import { useRoute } from 'vue-router'
import { company } from '@/config/company'
import { defaultSeo, type PageSeo } from '@/config/seo'

function upsertMeta(attr: 'name' | 'property', key: string, content: string) {
  let el = document.head.querySelector<HTMLMetaElement>(`meta[${attr}="${key}"]`)
  if (!el) {
    el = document.createElement('meta')
    el.setAttribute(attr, key)
    document.head.appendChild(el)
  }
  el.setAttribute('content', content)
}

export function applySeo(seo?: Partial<PageSeo>) {
  const title = seo?.title
    ? defaultSeo.titleTemplate.replace('%s', seo.title)
    : defaultSeo.defaultTitle
  const description = seo?.description || defaultSeo.description

  document.title = title
  upsertMeta('name', 'description', description)
  upsertMeta('property', 'og:title', title)
  upsertMeta('property', 'og:description', description)
  upsertMeta('property', 'og:site_name', company.shortName)
  upsertMeta('property', 'og:type', defaultSeo.type)
  upsertMeta('name', 'twitter:card', 'summary_large_image')
}

export function useSeo() {
  const route = useRoute()

  watch(
    () => route.meta,
    (meta) => {
      applySeo({
        title: typeof meta.title === 'string' ? meta.title : undefined,
        description: typeof meta.description === 'string' ? meta.description : undefined,
      })
    },
    { immediate: true, deep: true },
  )
}
