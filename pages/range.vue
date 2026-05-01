<template>
  <div class="container-pad section-pad">
    <MotionInView :in-view="true">
      <div class="max-w-3xl">
        <div class="text-xs font-semibold tracking-widest text-gold-500/90 uppercase">Division</div>
        <h1 class="mt-3 heading-page">Shooting Range</h1>
        <p class="mt-4 text-lead">
          A structured, safety-first range experience. From training and confidence building to membership options and bookings,
          TownRise Range supports responsible, progressive skill development.
        </p>
        <div class="mt-7 flex gap-3">
          <NuxtLink to="/contact" class="btn btn-primary">Book Session</NuxtLink>
          <NuxtLink to="/about" class="btn btn-secondary">Learn more</NuxtLink>
        </div>
      </div>
    </MotionInView>

    <div class="mt-12 grid gap-4 md:grid-cols-3">
      <MotionInView>
        <div class="card p-6">
          <div class="text-gold-500 text-sm font-semibold">Training</div>
          <p class="mt-3 text-sm text-white/70 leading-relaxed">
            Structured sessions focused on safety, fundamentals, and practical competence—suited to different experience levels.
          </p>
        </div>
      </MotionInView>
      <MotionInView :delay="120">
        <div class="card p-6">
          <div class="text-gold-500 text-sm font-semibold">Memberships</div>
          <p class="mt-3 text-sm text-white/70 leading-relaxed">
            Membership options designed for consistency—repeat practice, planned progression and access to curated sessions.
          </p>
        </div>
      </MotionInView>
      <MotionInView :delay="200">
        <div class="card p-6">
          <div class="text-gold-500 text-sm font-semibold">Bookings</div>
          <p class="mt-3 text-sm text-white/70 leading-relaxed">
            Simple scheduling with clear session windows and capacity control—built for smooth operations and guest flow.
          </p>
        </div>
      </MotionInView>
    </div>

    <MotionInView class="mt-12">
      <div class="card p-8 sm:p-10">
        <div class="grid gap-8 lg:grid-cols-12 lg:items-center">
          <div class="lg:col-span-8">
            <div class="text-sm font-semibold">Ready to book a session?</div>
            <p class="mt-3 text-sm text-white/70 leading-relaxed">
              Tell us your preferred date, group size, and experience level. We’ll confirm availability and next steps.
            </p>
          </div>
          <div class="lg:col-span-4 lg:flex lg:justify-end">
            <NuxtLink to="/contact" class="btn btn-primary w-full sm:w-auto">Book Session</NuxtLink>
          </div>
        </div>
      </div>
    </MotionInView>
  </div>
</template>

<script>
export default {
  name: 'RangePage',
  head() {
    return {
      title: 'Shooting Range',
      meta: [
        {
          hid: 'description',
          name: 'description',
          content: 'TownRise Shooting Range: training, memberships, and bookings. Safety-first range experiences in South Africa.'
        }
      ]
    }
  }
}
</script>

