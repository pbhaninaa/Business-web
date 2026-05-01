<template>
  <div class="container-pad py-14 sm:py-20">
    <MotionInView :in-view="true">
      <PageHeader
        eyebrow="TownRise Digital Solutions"
        title="Explore our growing ecosystem of business software products"
        subtitle="Each TownRise SaaS platform runs independently on its own domain. This page is the showcase and gateway—choose a product to visit the platform or learn more."
      />
    </MotionInView>

    <MotionInView class="mt-10">
      <div class="card p-5 sm:p-6">
        <div class="grid gap-4 lg:grid-cols-12 lg:items-center">
          <div class="lg:col-span-5">
            <label class="text-xs font-semibold text-white/60">Search</label>
            <input
              v-model.trim="q"
              class="inp mt-2"
              type="text"
              placeholder="Search products (POS, bookings, CRM...)"
            />
          </div>
          <div class="lg:col-span-4">
            <label class="text-xs font-semibold text-white/60">Category</label>
            <select v-model="category" class="inp mt-2">
              <option value="">All categories</option>
              <option v-for="c in categories" :key="c" :value="c">{{ c }}</option>
            </select>
          </div>
        </div>
      </div>
    </MotionInView>

    <!-- Only show apps from the Done folder for now. -->
    <section class="mt-16">
      <MotionInView variant="left">
        <SectionHeading
          eyebrow="From your Done folder"
          title="Other apps (links to be added)"
          subtitle="These are additional apps found in your local Done folder. You can update their links later."
        />
      </MotionInView>

      <div class="mt-8 grid gap-4 md:grid-cols-2 lg:grid-cols-3">
        <MotionInView v-for="p in visibleDoneFolder" :key="p.key">
          <ProductCard
            :icon="p.icon"
            :name="p.name"
            :category="p.category"
            :description="p.description"
            :visit-url="p.visitUrl"
            :learn-more-to="p.learnMoreTo"
            :featured="false"
            :demo="p.demo"
            tag="Done folder"
          />
        </MotionInView>
      </div>

      <div v-if="visibleDoneFolder.length === 0" class="mt-8 card p-8">
        <div class="text-sm font-semibold">No results</div>
        <p class="mt-2 text-sm text-white/70">
          Try a different search term or clear filters to view all apps.
        </p>
        <div class="mt-5 flex gap-3">
          <button class="btn btn-secondary" type="button" @click="reset">Clear filters</button>
          <NuxtLink class="btn btn-primary" to="/contact">Talk to us</NuxtLink>
        </div>
      </div>
    </section>

    <section class="mt-16">
      <MotionInView variant="left">
        <SectionHeading
          eyebrow="Coming soon"
          title="What we’re building next"
          subtitle="A forward roadmap aligned to real operational needs—scalable tooling with strong governance and reporting."
        />
      </MotionInView>

      <div class="mt-8 grid gap-4 md:grid-cols-2">
        <MotionInView v-for="c in comingSoon" :key="c.name">
          <div class="card p-6">
            <div class="flex items-start justify-between gap-4">
              <div class="flex items-center gap-3">
                <div class="h-11 w-11 rounded-2xl bg-white/5 ring-1 ring-white/10 grid place-items-center">
                  <span class="text-gold-500 font-extrabold">{{ c.icon }}</span>
                </div>
                <div>
                  <div class="text-base font-semibold tracking-tight">{{ c.name }}</div>
                  <div class="mt-1 text-xs text-white/60">{{ c.category }}</div>
                </div>
              </div>
              <span class="rounded-full border border-white/10 bg-white/5 px-3 py-1 text-[11px] font-semibold text-white/70">
                {{ c.status }}
              </span>
            </div>
            <p class="mt-4 text-sm text-white/70 leading-relaxed">
              {{ c.description }}
            </p>
            <div class="mt-6">
              <NuxtLink to="/contact" class="btn btn-secondary">Get early access</NuxtLink>
            </div>
          </div>
        </MotionInView>
      </div>
    </section>

    <section class="mt-16">
      <MotionInView variant="left">
        <SectionHeading
          eyebrow="Testimonials"
          title="Built for leaders who value clarity"
          subtitle="Our work focuses on measurable outcomes—visibility, accountability and operational speed."
        />
      </MotionInView>
      <div class="mt-8 grid gap-4 lg:grid-cols-3">
        <MotionInView>
          <div class="card p-6">
            <p class="text-sm text-white/75 leading-relaxed">
              “The biggest win is visibility. We can track performance, handle exceptions quickly, and standardise how teams work.”
            </p>
            <div class="mt-4 text-xs text-white/60">Operations Manager · Multi-site business</div>
          </div>
        </MotionInView>
        <MotionInView :delay="120">
          <div class="card p-6">
            <p class="text-sm text-white/75 leading-relaxed">
              “Premium interface, practical workflows, and reporting that leadership actually uses. Built for scale from day one.”
            </p>
            <div class="mt-4 text-xs text-white/60">Director · Retail group</div>
          </div>
        </MotionInView>
        <MotionInView :delay="200">
          <div class="card p-6">
            <p class="text-sm text-white/75 leading-relaxed">
              “Fast rollout, clean governance and consistent support. The systems helped us reduce manual work and improve control.”
            </p>
            <div class="mt-4 text-xs text-white/60">General Manager · Services organisation</div>
          </div>
        </MotionInView>
      </div>
    </section>

    <section class="mt-16 pb-6">
      <MotionInView>
        <div class="card p-8 sm:p-10 bg-gradient-to-br from-white/5 to-white/0">
          <div class="grid gap-8 lg:grid-cols-12 lg:items-center">
            <div class="lg:col-span-8">
              <div class="text-xs font-semibold tracking-widest text-gold-500/90 uppercase">Newsletter</div>
              <div class="mt-3 text-2xl font-semibold tracking-tight sm:text-3xl">
                Get product updates and new releases
              </div>
              <p class="mt-3 text-sm text-white/70 leading-relaxed">
                Stay ahead of updates across the TownRise digital ecosystem—new features, new products and operational insights.
              </p>
            </div>
            <div class="lg:col-span-4">
              <form class="flex gap-2" @submit.prevent="signedUp = true">
                <input class="inp flex-1" type="email" required placeholder="you@example.com" />
                <button class="btn btn-primary" type="submit">Sign up</button>
              </form>
              <div v-if="signedUp" class="mt-3 text-xs text-white/60">
                Added to your signup list—connect this to your provider when ready.
              </div>
            </div>
          </div>
        </div>
      </MotionInView>
    </section>
  </div>
</template>

<script>
import { products, comingSoon } from '~/data/products'

export default {
  name: 'ProductsIndexPage',
  data() {
    return {
      q: '',
      category: '',
      signedUp: false,
      products,
      comingSoon
    }
  },
  computed: {
    doneFolder() {
      return this.products.filter((p) => p.bucket === 'done-folder')
    },
    categories() {
      return Array.from(new Set(this.doneFolder.map((p) => p.category))).sort()
    },
    filteredAll() {
      const query = this.q.toLowerCase()
      return this.doneFolder.filter((p) => {
        const matchesQuery =
          !query ||
          p.name.toLowerCase().includes(query) ||
          p.description.toLowerCase().includes(query) ||
          p.category.toLowerCase().includes(query)
        const matchesCat = !this.category || p.category === this.category
        return matchesQuery && matchesCat
      })
    },
    visibleDoneFolder() {
      return this.filteredAll
    }
  },
  methods: {
    reset() {
      this.q = ''
      this.category = ''
    }
  },
  head() {
    return {
      title: 'Products',
      meta: [
        {
          hid: 'description',
          name: 'description',
          content:
            'TownRise Digital Solutions: browse our SaaS ecosystem including POS, bookings, CRM, inventory, HR, security control and analytics.'
        }
      ]
    }
  }
}
</script>

