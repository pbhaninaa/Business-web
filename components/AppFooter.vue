<template>
  <footer class="border-t border-white/10 bg-navy-950">
    <div class="container-pad py-12">
      <div class="grid gap-10 lg:grid-cols-12">
        <div class="lg:col-span-4">
          <div class="flex items-center gap-3">
            <div class="h-10 w-10 rounded-2xl bg-white/5 ring-1 ring-white/10 grid place-items-center">
              <span class="text-gold-500 font-extrabold tracking-tight">TR</span>
            </div>
            <div>
              <div class="font-semibold">TownRise Holdings (Pty) Ltd</div>
              <div class="text-sm text-white/60">Building Businesses. Empowering Communities. Creating Growth.</div>
            </div>
          </div>
          <p class="mt-5 text-sm text-white/70 leading-relaxed">
            A diversified South African group delivering trusted security services, hospitality experiences, and future-focused
            technology platforms. We build resilient operations and scalable systems that help businesses grow.
          </p>
          <div class="mt-5 flex gap-3 text-sm">
            <a class="text-white/70 hover:text-white transition" href="#" aria-label="LinkedIn">LinkedIn</a>
            <span class="text-white/30">/</span>
            <a class="text-white/70 hover:text-white transition" href="#" aria-label="X">X</a>
            <span class="text-white/30">/</span>
            <a class="text-white/70 hover:text-white transition" href="#" aria-label="Facebook">Facebook</a>
          </div>
        </div>

        <div class="grid gap-10 sm:grid-cols-2 lg:col-span-8 lg:grid-cols-4">
          <div>
            <div class="text-sm font-semibold">Divisions</div>
            <ul class="mt-4 grid gap-2 text-sm text-white/70">
              <li><NuxtLink class="hover:text-white transition" to="/security">Security</NuxtLink></li>
              <li><NuxtLink class="hover:text-white transition" to="/range">Shooting Range</NuxtLink></li>
              <li><NuxtLink class="hover:text-white transition" to="/stay">Accommodation</NuxtLink></li>
              <li><NuxtLink class="hover:text-white transition" to="/tech">Technology</NuxtLink></li>
            </ul>
          </div>

          <div>
            <div class="text-sm font-semibold">Software Products</div>
            <ul class="mt-4 grid gap-2 text-sm text-white/70">
              <li><NuxtLink class="hover:text-white transition" to="/products">Products Directory</NuxtLink></li>
              <li><span class="text-white/50">TownRise POS</span></li>
              <li><span class="text-white/50">TownRise CRM</span></li>
              <li><span class="text-white/50">TownRise Bookings</span></li>
            </ul>
          </div>

          <div>
            <div class="text-sm font-semibold">Company</div>
            <ul class="mt-4 grid gap-2 text-sm text-white/70">
              <li><NuxtLink class="hover:text-white transition" to="/about">About</NuxtLink></li>
              <li><NuxtLink class="hover:text-white transition" to="/contact">Contact</NuxtLink></li>
              <li><a class="hover:text-white transition" href="mailto:info@townrise.co.za">info@townrise.co.za</a></li>
              <li><span class="text-white/50">South Africa</span></li>
            </ul>
          </div>

          <div>
            <div class="text-sm font-semibold">Legal</div>
            <ul class="mt-4 grid gap-2 text-sm text-white/70">
              <li><a class="hover:text-white transition" href="#">Privacy Policy</a></li>
              <li><a class="hover:text-white transition" href="#">Terms of Use</a></li>
              <li><a class="hover:text-white transition" href="#">PAIA</a></li>
              <li><a class="hover:text-white transition" href="#">POPIA</a></li>
            </ul>
          </div>
        </div>
      </div>

      <div class="mt-10 flex flex-col gap-3 border-t border-white/10 pt-6 text-xs text-white/60 sm:flex-row sm:items-center sm:justify-between">
        <div>© {{ new Date().getFullYear() }} TownRise Holdings (Pty) Ltd. All rights reserved.</div>
        <div class="flex gap-4">
          <NuxtLink class="hover:text-white transition" to="/security">Security</NuxtLink>
          <NuxtLink class="hover:text-white transition" to="/tech">Technology</NuxtLink>
          <NuxtLink class="hover:text-white transition" to="/products">Products</NuxtLink>
        </div>
      </div>
    </div>
  </footer>
</template>

<script>
export default { name: 'AppFooter' }
</script>

