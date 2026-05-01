<template>
  <div class="container-pad py-14 sm:py-20">
    <MotionInView :in-view="true">
      <PageHeader
        eyebrow="Division"
        title="Software & Technology"
        subtitle="We build modern software that supports real-world operations—websites, mobile apps, POS systems, automation and bespoke tools. Designed for security, reliability and scale."
      >
        <template #actions>
          <NuxtLink to="/contact" class="btn btn-primary">Start Project</NuxtLink>
          <NuxtLink to="/products" class="btn btn-secondary">Explore SaaS</NuxtLink>
        </template>
      </PageHeader>
    </MotionInView>

    <div class="mt-12 grid gap-4 md:grid-cols-2">
      <MotionInView>
        <div class="card p-6">
          <div class="text-gold-500 text-sm font-semibold">Websites</div>
          <p class="mt-3 text-sm text-white/70 leading-relaxed">
            Premium websites designed for trust, performance and conversion—SEO-ready and mobile responsive by default.
          </p>
        </div>
      </MotionInView>
      <MotionInView :delay="100">
        <div class="card p-6">
          <div class="text-gold-500 text-sm font-semibold">Mobile apps</div>
          <p class="mt-3 text-sm text-white/70 leading-relaxed">
            Native-feel experiences for customers and staff—focused on usability, offline tolerance and secure data flow.
          </p>
        </div>
      </MotionInView>
      <!-- <MotionInView :delay="160">
        <div class="card p-6">
          <div class="text-gold-500 text-sm font-semibold">POS systems</div>
          <p class="mt-3 text-sm text-white/70 leading-relaxed">
            Retail workflows that move fast—pricing, cashier control, receipts and multi-branch operations.
          </p>
        </div>
      </MotionInView> -->
      <MotionInView :delay="220">
        <div class="card p-6">
          <div class="text-gold-500 text-sm font-semibold">Automation & custom software</div>
          <p class="mt-3 text-sm text-white/70 leading-relaxed">
            Reduce manual work with integrations and workflow automation—built around governance, auditability and performance.
          </p>
        </div>
      </MotionInView>
    </div>

    <MotionInView class="mt-12">
      <div class="card p-8 sm:p-10">
        <div class="grid gap-8 lg:grid-cols-12 lg:items-center">
          <div class="lg:col-span-8">
            <div class="text-sm font-semibold">Need a system built or modernised?</div>
            <p class="mt-3 text-sm text-white/70 leading-relaxed">
              Share your goals, timelines and constraints. We’ll propose an approach that balances speed, quality and long-term maintainability.
            </p>
          </div>
          <div class="lg:col-span-4 lg:flex lg:justify-end">
            <NuxtLink to="/contact" class="btn btn-primary w-full sm:w-auto">Start Project</NuxtLink>
          </div>
        </div>
      </div>
    </MotionInView>
  </div>
</template>

<script>
export default {
  name: 'TechPage',
  head() {
    return {
      title: 'Technology',
      meta: [
        {
          hid: 'description',
          name: 'description',
          content: 'TownRise Technology: websites, mobile apps, POS systems, automation and custom software built for scale.'
        }
      ]
    }
  }
}
</script>

