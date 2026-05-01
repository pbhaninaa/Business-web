<template>
  <div class="container-pad py-14 sm:py-20">
    <MotionInView :in-view="true">
      <div class="max-w-4xl">
        <PageHeader eyebrow="Product" :title="product.name" :subtitle="product.description">
          <template #actions>
            <a class="btn btn-primary" :href="product.visitUrl" target="_blank" rel="noopener noreferrer">
              Visit Platform
            </a>
            <NuxtLink class="btn btn-secondary" to="/products">Back to directory</NuxtLink>
          </template>
        </PageHeader>
        <div class="mt-6 inline-flex items-center gap-2 rounded-full border border-white/10 bg-white/5 px-4 py-2 text-xs font-semibold text-white/75">
          Category: <span class="text-white">{{ product.category }}</span>
        </div>
      </div>
    </MotionInView>

    <MotionInView class="mt-12">
      <div class="card p-8 sm:p-10">
        <div class="grid gap-8 lg:grid-cols-12 lg:items-center">
          <div class="lg:col-span-8">
            <div class="text-sm font-semibold">Looking for a tailored rollout?</div>
            <p class="mt-3 text-sm text-white/70 leading-relaxed">
              TownRise platforms are deployed per organisation. Reach out for pricing, onboarding, and integration guidance.
            </p>
          </div>
          <div class="lg:col-span-4 lg:flex lg:justify-end">
            <NuxtLink to="/contact" class="btn btn-primary w-full sm:w-auto">Contact sales</NuxtLink>
          </div>
        </div>
      </div>
    </MotionInView>
  </div>
</template>

<script>
import { products } from '~/data/products'

export default {
  name: 'ProductDetailPage',
  asyncData({ params, error }) {
    const normalizeSlug = (value) => {
      let s = String(value || '')
      try {
        s = decodeURIComponent(s)
      } catch (_) {
        // ignore decode errors; keep raw
      }
      return s
        .toLowerCase()
        .trim()
        .replace(/\/+$/g, '')
        .replace(/_/g, '-')
    }

    const slugify = (s) =>
      normalizeSlug(s)
        .replace(/['"]/g, '')
        .replace(/[^a-z0-9]+/g, '-')
        .replace(/(^-|-$)/g, '')

    const slug = slugify(params && params.slug ? params.slug : '')

    const product = products.find((p) => {
      if (!p) return false
      const key = slugify(p.key)
      const name = slugify(p.name)
      const learnMore = slugify(String(p.learnMoreTo || '').replace(/^\/products\//, ''))

      if (key === slug) return true
      if (name === slug) return true
      if (learnMore === slug) return true
      return false
    })
    if (!product) return error({ statusCode: 404, message: 'Product not found' })
    return { product }
  },
  head() {
    return {
      title: this.product ? this.product.name : 'Product',
      meta: [
        {
          hid: 'description',
          name: 'description',
          content: this.product ? this.product.description : 'TownRise software product.'
        }
      ]
    }
  }
}
</script>

