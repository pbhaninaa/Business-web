<template>
  <div class="container-pad section-pad">
    <MotionInView :in-view="true">
      <div class="max-w-3xl">
        <div class="text-xs font-semibold tracking-widest text-gold-500/90 uppercase">Division</div>
        <h1 class="mt-3 heading-page">Security Services</h1>
        <p class="mt-4 text-lead">
          Professional guarding and security support built on disciplined staffing, clear SOPs, and operational visibility.
          TownRise Security helps organisations protect people, property and continuity.
        </p>
        <div class="mt-7 flex gap-3">
          <NuxtLink to="/contact" class="btn btn-primary">Request Quote</NuxtLink>
          <NuxtLink to="/about" class="btn btn-secondary">About TownRise</NuxtLink>
        </div>
      </div>
    </MotionInView>

    <div class="mt-12 grid gap-4 md:grid-cols-2">
      <MotionInView>
        <div class="card p-6">
          <div class="text-gold-500 text-sm font-semibold">Guarding</div>
          <p class="mt-3 text-sm text-white/70 leading-relaxed">
            Trained personnel for access control, patrols, asset protection and incident readiness—aligned to your environment.
          </p>
        </div>
      </MotionInView>
      <MotionInView :delay="100">
        <div class="card p-6">
          <div class="text-gold-500 text-sm font-semibold">CCTV</div>
          <p class="mt-3 text-sm text-white/70 leading-relaxed">
            Practical camera oversight and response processes to improve detection, evidence quality and accountability.
          </p>
        </div>
      </MotionInView>
      <MotionInView :delay="160">
        <div class="card p-6">
          <div class="text-gold-500 text-sm font-semibold">Event security</div>
          <p class="mt-3 text-sm text-white/70 leading-relaxed">
            Structured crowd management, entry control and risk planning—designed for smooth guest experiences.
          </p>
        </div>
      </MotionInView>
      <MotionInView :delay="220">
        <div class="card p-6">
          <div class="text-gold-500 text-sm font-semibold">Commercial security</div>
          <p class="mt-3 text-sm text-white/70 leading-relaxed">
            Reliable coverage for offices, retail and industrial sites—supervision, reporting and consistent service delivery.
          </p>
        </div>
      </MotionInView>
    </div>

    <MotionInView class="mt-12">
      <div class="card p-8 sm:p-10">
        <div class="grid gap-8 lg:grid-cols-12 lg:items-center">
          <div class="lg:col-span-8">
            <div class="text-sm font-semibold">Need security coverage you can measure?</div>
            <p class="mt-3 text-sm text-white/70 leading-relaxed">
              Share your site details, hours, and risk profile. We’ll respond with a structured proposal aligned to your requirements.
            </p>
          </div>
          <div class="lg:col-span-4 lg:flex lg:justify-end">
            <NuxtLink to="/contact" class="btn btn-primary w-full sm:w-auto">Request Quote</NuxtLink>
          </div>
        </div>
      </div>
    </MotionInView>
  </div>
</template>

<script>
export default {
  name: 'SecurityPage',
  head() {
    return {
      title: 'Security',
      meta: [
        {
          hid: 'description',
          name: 'description',
          content:
            'TownRise Security Services: guarding, CCTV, event security, and commercial security across South Africa.'
        }
      ]
    }
  }
}
</script>

