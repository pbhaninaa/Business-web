<template>
  <div class="container-pad py-14 sm:py-20">
    <MotionInView :in-view="true">
      <PageHeader
        eyebrow="Contact"
        title="Talk to TownRise"
        subtitle="Tell us what you need—security coverage, accommodation enquiries, range sessions, or a technology project. We’ll route your request to the right team and respond quickly."
      />
    </MotionInView>

    <div class="mt-12 grid gap-6 lg:grid-cols-12">
      <MotionInView class="lg:col-span-7">
        <div class="card p-6 sm:p-8">
          <div class="text-sm font-semibold">Send an enquiry</div>
          <p class="mt-2 text-sm text-white/70">
            This form is a contact gateway. It does not create accounts or logins for any SaaS platform.
          </p>

          <form class="mt-6 grid gap-4" @submit.prevent="submitted = true">
            <div class="grid gap-4 sm:grid-cols-2">
              <label class="grid gap-2 text-sm">
                <span class="text-white/70">Full name</span>
                <input class="inp" required type="text" placeholder="Your name" />
              </label>
              <label class="grid gap-2 text-sm">
                <span class="text-white/70">Email</span>
                <input class="inp" required type="email" placeholder="you@example.com" />
              </label>
            </div>
            <label class="grid gap-2 text-sm">
              <span class="text-white/70">Service area</span>
              <select class="inp" required>
                <option value="" disabled selected>Select a division</option>
                <option>Security</option>
                <option>Shooting Range</option>
                <option>Accommodation</option>
                <option>Technology</option>
                <option>Software Products</option>
              </select>
            </label>
            <label class="grid gap-2 text-sm">
              <span class="text-white/70">Message</span>
              <textarea class="inp min-h-[120px]" required placeholder="Describe your requirements..." />
            </label>
            <div class="flex flex-col gap-3 sm:flex-row sm:items-center sm:justify-between">
              <button class="btn btn-primary" type="submit">Submit</button>
              <div class="text-xs text-white/50">
                Or email <a class="text-white/70 hover:text-white" href="mailto:info@townrise.co.za">info@townrise.co.za</a>
              </div>
            </div>
            <div v-if="submitted" class="mt-2 rounded-2xl border border-green-500/20 bg-green-500/10 p-4 text-sm text-green-500">
              Thanks—your message is ready to send. Wire this form to your email/API endpoint when you’re ready.
            </div>
          </form>
        </div>
      </MotionInView>

      <MotionInView class="lg:col-span-5" :delay="120" variant="right">
        <div class="card p-6 sm:p-8">
          <div class="text-sm font-semibold">Company information</div>
          <div class="mt-5 grid gap-4 text-sm text-white/70">
            <div>
              <div class="text-white/80 font-semibold">TownRise Holdings (Pty) Ltd</div>
              <div class="mt-1">South Africa</div>
            </div>
            <div>
              <div class="text-white/80 font-semibold">Email</div>
              <a class="mt-1 inline-block hover:text-white" href="mailto:info@townrise.co.za">info@townrise.co.za</a>
            </div>
            <div>
              <div class="text-white/80 font-semibold">Quick links</div>
              <div class="mt-2 grid gap-2">
                <NuxtLink class="hover:text-white" to="/security">Request security quote</NuxtLink>
                <NuxtLink class="hover:text-white" to="/range">Book range session</NuxtLink>
                <NuxtLink class="hover:text-white" to="/stay">Book accommodation</NuxtLink>
                <NuxtLink class="hover:text-white" to="/tech">Start a tech project</NuxtLink>
                <NuxtLink class="hover:text-white" to="/products">Browse SaaS products</NuxtLink>
              </div>
            </div>
          </div>
        </div>

        <div class="mt-6 card p-6 sm:p-8">
          <div class="text-sm font-semibold">Newsletter</div>
          <p class="mt-2 text-sm text-white/70">
            Receive new product announcements and operational insights.
          </p>
          <form class="mt-4 flex gap-2" @submit.prevent="newsletter = true">
            <input class="inp flex-1" type="email" required placeholder="you@example.com" />
            <button class="btn btn-secondary" type="submit">Sign up</button>
          </form>
          <div v-if="newsletter" class="mt-3 text-xs text-white/60">
            Added to your signup list—connect this to your provider when ready.
          </div>
        </div>
      </MotionInView>
    </div>
  </div>
</template>

<script>
export default {
  name: 'ContactPage',
  data() {
    return { submitted: false, newsletter: false }
  },
  head() {
    return {
      title: 'Contact',
      meta: [
        {
          hid: 'description',
          name: 'description',
          content: 'Contact TownRise Holdings (Pty) Ltd for security, accommodation, range bookings, technology projects, or SaaS products.'
        }
      ]
    }
  }
}
</script>

<style scoped>
</style>

