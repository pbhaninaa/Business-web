<template>
  <div class="container-pad py-14 sm:py-20">
    <MotionInView :in-view="true">
      <PageHeader
        eyebrow="Company"
        title="About TownRise"
        subtitle="TownRise Holdings (Pty) Ltd is a diversified group built to deliver dependable services and scalable technology. Our approach is simple: strong governance, practical operations, and platforms that make performance measurable."
      />
    </MotionInView>

    <div class="mt-12 grid gap-4 md:grid-cols-3">
      <MotionInView>
        <div class="card p-6">
          <div class="text-gold-500 text-sm font-semibold">Mission</div>
          <p class="mt-3 text-sm text-white/70 leading-relaxed">
            Build businesses that serve communities—creating jobs, improving service delivery, and strengthening outcomes.
          </p>
        </div>
      </MotionInView>
      <MotionInView :delay="120">
        <div class="card p-6">
          <div class="text-gold-500 text-sm font-semibold">Values</div>
          <p class="mt-3 text-sm text-white/70 leading-relaxed">
            Integrity, accountability, service excellence, and continuous improvement—measured in real-world results.
          </p>
        </div>
      </MotionInView>
      <MotionInView :delay="200">
        <div class="card p-6">
          <div class="text-gold-500 text-sm font-semibold">Focus</div>
          <p class="mt-3 text-sm text-white/70 leading-relaxed">
            Security, hospitality, and technology—sectors where trust and consistency matter most.
          </p>
        </div>
      </MotionInView>
    </div>

    <MotionInView class="mt-12">
      <div class="card p-8 sm:p-10">
        <div class="grid gap-8 lg:grid-cols-12 lg:items-center">
          <div class="lg:col-span-8">
            <div class="text-sm font-semibold">Tagline</div>
            <p class="mt-3 text-lg font-semibold tracking-tight">
              Building Businesses. Empowering Communities. Creating Growth.
            </p>
            <p class="mt-3 text-sm text-white/70 leading-relaxed">
              We’re committed to building durable businesses that deliver value to clients and uplift the communities we operate in.
            </p>
          </div>
          <div class="lg:col-span-4 lg:flex lg:justify-end">
            <NuxtLink to="/contact" class="btn btn-primary w-full sm:w-auto">Contact us</NuxtLink>
          </div>
        </div>
      </div>
    </MotionInView>
  </div>
</template>

<script>
export default {
  name: 'AboutPage',
  head() {
    return {
      title: 'About',
      meta: [
        {
          hid: 'description',
          name: 'description',
          content: 'About TownRise Holdings (Pty) Ltd — a diversified South African group building services and scalable technology.'
        }
      ]
    }
  }
}
</script>

