<template>
  <div class="container-pad section-pad">
    <MotionInView :in-view="true">
      <div class="max-w-3xl">
        <div class="text-xs font-semibold tracking-widest text-gold-500/90 uppercase">Division</div>
        <h1 class="mt-3 heading-page">Accommodation</h1>
        <p class="mt-4 text-lead">
          Comfortable stays designed for rest and reliability. Whether it’s business travel, weekend getaways, or longer reservations,
          TownRise Stay focuses on clean standards, smooth booking operations, and guest care.
        </p>
        <div class="mt-7 flex gap-3">
          <NuxtLink to="/contact" class="btn btn-primary">Book Stay</NuxtLink>
          <NuxtLink to="/products" class="btn btn-secondary">View Bookings Platform</NuxtLink>
        </div>
      </div>
    </MotionInView>

    <div class="mt-12 grid gap-4 md:grid-cols-3">
      <MotionInView>
        <div class="card p-6">
          <div class="text-gold-500 text-sm font-semibold">Rooms</div>
          <p class="mt-3 text-sm text-white/70 leading-relaxed">
            Practical, well-prepared rooms with a focus on comfort, cleanliness, and consistent service delivery.
          </p>
        </div>
      </MotionInView>
      <MotionInView :delay="120">
        <div class="card p-6">
          <div class="text-gold-500 text-sm font-semibold">Getaways</div>
          <p class="mt-3 text-sm text-white/70 leading-relaxed">
            Short breaks designed around convenience and quality—ideal for weekends, local tourism, and family stays.
          </p>
        </div>
      </MotionInView>
      <MotionInView :delay="200">
        <div class="card p-6">
          <div class="text-gold-500 text-sm font-semibold">Reservations</div>
          <p class="mt-3 text-sm text-white/70 leading-relaxed">
            Clear confirmations, consistent communication, and booking support that reduces friction from enquiry to check-out.
          </p>
        </div>
      </MotionInView>
    </div>

    <MotionInView class="mt-12">
      <div class="card p-8 sm:p-10">
        <div class="grid gap-8 lg:grid-cols-12 lg:items-center">
          <div class="lg:col-span-8">
            <div class="text-sm font-semibold">Planning a stay?</div>
            <p class="mt-3 text-sm text-white/70 leading-relaxed">
              Share dates, location preference, and guest count. We’ll confirm options and guide you through reservations.
            </p>
          </div>
          <div class="lg:col-span-4 lg:flex lg:justify-end">
            <NuxtLink to="/contact" class="btn btn-primary w-full sm:w-auto">Book Stay</NuxtLink>
          </div>
        </div>
      </div>
    </MotionInView>
  </div>
</template>

<script>
export default {
  name: 'StayPage',
  head() {
    return {
      title: 'Accommodation',
      meta: [
        {
          hid: 'description',
          name: 'description',
          content: 'TownRise Accommodation: rooms, getaways and reservations with reliable guest service across South Africa.'
        }
      ]
    }
  }
}
</script>

