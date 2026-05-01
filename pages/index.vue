<template>
  <div>
    <section class="relative overflow-hidden">
      <div class="absolute inset-0 bg-hero-grid" />
      <div class="absolute inset-0 bg-gradient-to-b from-navy-950/0 via-navy-950/40 to-navy-950" />

      <div class="container-pad relative py-16 sm:py-24">
        <MotionInView :in-view="true" variant="rise">
          <div class="max-w-3xl">
            <div class="badge px-4 py-2 text-xs">
              <span class="h-2 w-2 rounded-full bg-green-500" />
              South African diversified group
            </div>
            <h1 class="mt-6 heading-hero">
              TownRise Holdings
            </h1>
            <p class="mt-4 text-lead">
              A diversified business group delivering security, hospitality, technology and digital platforms across South Africa.
            </p>
            <div class="mt-8 flex flex-col gap-3 sm:flex-row">
              <NuxtLink to="#divisions" class="btn btn-primary">Explore Divisions</NuxtLink>
              <NuxtLink to="/products" class="btn btn-secondary">View SaaS Products</NuxtLink>
            </div>
            <p class="mt-6 text-sm text-white/60">
              <span class="text-white/80 font-semibold">Tagline:</span>
              Building Businesses. Empowering Communities. Creating Growth.
            </p>
          </div>
        </MotionInView>
      </div>
    </section>

    <section class="container-pad section-pad">
      <MotionInView variant="left">
        <SectionHeading
          eyebrow="About TownRise"
          title="A holdings group built for long-term value"
          subtitle="We operate across essential sectors and build durable platforms that improve service delivery, strengthen controls, and unlock growth."
        />
      </MotionInView>

      <div class="mt-10 grid gap-4 md:grid-cols-3">
        <MotionInView :delay="0">
          <div class="card p-6">
            <div class="text-gold-500 text-sm font-semibold">Trust & Compliance</div>
            <p class="mt-3 text-sm text-white/70 leading-relaxed">
              We design operations around accountability, reporting, and measurable service outcomes—built for regulated environments.
            </p>
          </div>
        </MotionInView>
        <MotionInView :delay="80">
          <div class="card p-6">
            <div class="text-gold-500 text-sm font-semibold">Operational Excellence</div>
            <p class="mt-3 text-sm text-white/70 leading-relaxed">
              Clear processes, strong supervision, and practical tooling—delivering consistent execution across teams and sites.
            </p>
          </div>
        </MotionInView>
        <MotionInView :delay="160">
          <div class="card p-6">
            <div class="text-gold-500 text-sm font-semibold">Technology Advantage</div>
            <p class="mt-3 text-sm text-white/70 leading-relaxed">
              Our digital ecosystem reduces friction, improves visibility, and scales reliably as your business expands.
            </p>
          </div>
        </MotionInView>
      </div>
    </section>

    <section id="divisions" class="container-pad section-pad">
      <MotionInView variant="left">
        <SectionHeading
          eyebrow="Divisions"
          title="Specialised businesses, one standard of excellence"
          subtitle="From security and hospitality to software delivery, each division is led by a clear mandate: protect, serve, and grow."
        />
      </MotionInView>

      <div class="mt-10 grid gap-4 md:grid-cols-2">
        <MotionInView>
          <DivisionCard
            to="/security"
            icon="⛨"
            label="Security"
            title="Guarding, CCTV & commercial protection"
            description="Professional security services with disciplined staffing, clear SOPs, and management visibility."
          />
        </MotionInView>
        <MotionInView :delay="90">
          <DivisionCard
            to="/range"
            icon="◎"
            label="Range"
            title="Training, memberships & bookings"
            description="Structured range experiences designed for safety, confidence, and progressive competency."
          />
        </MotionInView>
        <MotionInView :delay="140">
          <DivisionCard
            to="/stay"
            icon="⌂"
            label="Stay"
            title="Rooms, getaways & reservations"
            description="Comfortable accommodation options supported by efficient booking operations and guest care."
          />
        </MotionInView>
        <MotionInView :delay="190">
          <DivisionCard
            to="/tech"
            icon="⌁"
            label="Technology"
            title="Web, mobile, automation & custom software"
            description="Build and modernise systems that run businesses—designed for reliability, security and scale."
          />
        </MotionInView>
      </div>
    </section>

    <section class="container-pad section-pad">
      <div class="grid gap-10 lg:grid-cols-12 lg:items-center">
        <MotionInView class="lg:col-span-5" variant="left">
          <SectionHeading
            eyebrow="Why choose us"
            title="A partner that thinks in systems"
            subtitle="TownRise combines service delivery with modern operating models—so outcomes are consistent, measurable, and scalable."
          />
          <ul class="mt-6 grid gap-3 text-sm text-white/70">
            <li class="flex gap-3"><span class="text-green-500">●</span> Clear governance and performance reporting.</li>
            <li class="flex gap-3"><span class="text-green-500">●</span> Practical technology to reduce risk and friction.</li>
            <li class="flex gap-3"><span class="text-green-500">●</span> Strong service culture across every division.</li>
          </ul>
          <div class="mt-8 flex gap-3">
            <NuxtLink to="/about" class="btn btn-secondary">Learn more</NuxtLink>
            <NuxtLink to="/contact" class="btn btn-primary">Get in touch</NuxtLink>
          </div>
        </MotionInView>

        <MotionInView class="lg:col-span-7" variant="right">
          <div class="card p-7">
            <div class="text-sm font-semibold text-white/80">Technology ecosystem</div>
            <p class="mt-3 text-sm text-white/70 leading-relaxed">
              Our SaaS products connect operations to insight—supporting security control, bookings, retail, inventory, HR and analytics.
              The main website is the showcase; each platform runs independently on its own domain.
            </p>
            <div class="mt-6 grid gap-3 sm:grid-cols-2">
              <div class="rounded-2xl border border-white/10 bg-white/5 p-4">
                <div class="text-gold-500 text-xs font-semibold">Unified visibility</div>
                <div class="mt-2 text-sm text-white/70">Reports and signals that help leaders make faster decisions.</div>
              </div>
              <div class="rounded-2xl border border-white/10 bg-white/5 p-4">
                <div class="text-gold-500 text-xs font-semibold">Security-first</div>
                <div class="mt-2 text-sm text-white/70">Controls built for accountability and operational resilience.</div>
              </div>
              <div class="rounded-2xl border border-white/10 bg-white/5 p-4">
                <div class="text-gold-500 text-xs font-semibold">Scalable by design</div>
                <div class="mt-2 text-sm text-white/70">Systems that support multi-site growth and standardised execution.</div>
              </div>
              <div class="rounded-2xl border border-white/10 bg-white/5 p-4">
                <div class="text-gold-500 text-xs font-semibold">Client-ready</div>
                <div class="mt-2 text-sm text-white/70">Professional experiences for staff, customers and stakeholders.</div>
              </div>
            </div>
            <div class="mt-7">
              <NuxtLink to="/products" class="btn btn-primary">Explore products</NuxtLink>
            </div>
          </div>
        </MotionInView>
      </div>
    </section>

    <section class="container-pad pb-20">
      <MotionInView>
        <div class="card p-8 sm:p-10 bg-gradient-to-br from-white/5 to-white/0">
          <div class="grid gap-8 lg:grid-cols-12 lg:items-center">
            <div class="lg:col-span-8">
              <div class="text-xs font-semibold tracking-widest text-gold-500/90 uppercase">Ready to build?</div>
              <div class="mt-3 text-2xl font-semibold tracking-tight sm:text-3xl">
                Let’s design a solution that protects operations and accelerates growth.
              </div>
              <p class="mt-3 text-sm text-white/70 leading-relaxed">
                Tell us what you’re building. We’ll recommend the right division—and the right platform—to support your next step.
              </p>
            </div>
            <div class="lg:col-span-4 flex gap-3 lg:justify-end">
              <NuxtLink to="/contact" class="btn btn-primary w-full sm:w-auto">Contact TownRise</NuxtLink>
              <NuxtLink to="/products" class="btn btn-secondary w-full sm:w-auto">View SaaS</NuxtLink>
            </div>
          </div>
        </div>
      </MotionInView>
    </section>
  </div>
</template>

<script>
export default {
  name: 'HomePage',
  head() {
    return {
      title: 'Home',
      meta: [
        {
          hid: 'description',
          name: 'description',
          content:
            'TownRise Holdings is a diversified South African group delivering security, hospitality, technology and digital platforms.'
        }
      ]
    }
  }
}
</script>

