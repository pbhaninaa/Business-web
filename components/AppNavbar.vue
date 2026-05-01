<template>
  <header class="sticky top-0 z-50 border-b border-white/10 bg-navy-950/70 backdrop-blur">
    <div class="container-pad">
      <div class="flex h-16 items-center justify-between">
        <NuxtLink to="/" class="flex items-center gap-3">
          <div class="h-10 w-10 rounded-2xl bg-white/5 ring-1 ring-white/10 grid place-items-center">
            <span class="text-gold-500 font-extrabold tracking-tight">TR</span>
          </div>
          <div class="leading-tight">
            <div class="text-sm font-semibold">TownRise Holdings</div>
            <div class="text-xs text-white/60">Pty Ltd · South Africa</div>
          </div>
        </NuxtLink>

        <nav class="hidden items-center gap-7 md:flex">
          <NuxtLink class="navlink" to="/" exact>Home</NuxtLink>
          <div class="relative">
            <button
              class="navlink inline-flex items-center gap-2"
              type="button"
              aria-haspopup="menu"
              :aria-expanded="open ? 'true' : 'false'"
              @click="toggleDivisions"
              @keydown.esc.prevent="open=false"
            >
              Divisions
              <span class="text-white/60">▾</span>
            </button>
            <div
              v-show="open"
              class="absolute left-0 mt-3 w-64 rounded-2xl border border-white/10 bg-navy-900/95 p-2 shadow-glow"
              role="menu"
            >
              <NuxtLink class="dd" to="/security" @click.native="open=false">Security</NuxtLink>
              <NuxtLink class="dd" to="/range" @click.native="open=false">Shooting Range</NuxtLink>
              <NuxtLink class="dd" to="/stay" @click.native="open=false">Accommodation</NuxtLink>
              <NuxtLink class="dd" to="/tech" @click.native="open=false">Technology</NuxtLink>
            </div>
          </div>
          <NuxtLink class="navlink" to="/products">Products</NuxtLink>
          <NuxtLink class="navlink" to="/about">About</NuxtLink>
          <NuxtLink class="navlink" to="/contact">Contact</NuxtLink>
        </nav>

        <!-- <div class="hidden md:flex items-center gap-3">
          <NuxtLink to="/products" class="btn btn-secondary">View SaaS</NuxtLink>
          <NuxtLink to="/contact" class="btn btn-primary">Talk to us</NuxtLink>
        </div> -->

        <button
          class="md:hidden btn btn-secondary px-3 py-2"
          type="button"
          aria-label="Open menu"
          @click="mobileOpen = !mobileOpen"
        >
          ☰
        </button>
      </div>

      <div v-show="mobileOpen" class="md:hidden pb-4">
        <div class="mt-2 grid gap-2 rounded-2xl border border-white/10 bg-white/5 p-3">
          <NuxtLink class="mnav" to="/" @click.native="mobileOpen=false">Home</NuxtLink>
          <NuxtLink class="mnav" to="/security" @click.native="mobileOpen=false">Security</NuxtLink>
          <NuxtLink class="mnav" to="/range" @click.native="mobileOpen=false">Shooting Range</NuxtLink>
          <NuxtLink class="mnav" to="/stay" @click.native="mobileOpen=false">Accommodation</NuxtLink>
          <NuxtLink class="mnav" to="/tech" @click.native="mobileOpen=false">Technology</NuxtLink>
          <NuxtLink class="mnav" to="/products" @click.native="mobileOpen=false">Products</NuxtLink>
          <NuxtLink class="mnav" to="/about" @click.native="mobileOpen=false">About</NuxtLink>
          <NuxtLink class="mnav" to="/contact" @click.native="mobileOpen=false">Contact</NuxtLink>
          <div class="grid grid-cols-2 gap-2 pt-2">
            <NuxtLink to="/products" class="btn btn-secondary w-full" @click.native="mobileOpen=false">View SaaS</NuxtLink>
            <NuxtLink to="/contact" class="btn btn-primary w-full" @click.native="mobileOpen=false">Talk to us</NuxtLink>
          </div>
        </div>
      </div>
    </div>
  </header>
</template>

<script>
export default {
  name: 'AppNavbar',
  data() {
    return { open: false, mobileOpen: false }
  },
  watch: {
    $route() {
      this.open = false
      this.mobileOpen = false
    }
  },
  mounted() {
    this._onDocClick = (e) => {
      const root = this.$el
      if (!root || root.contains(e.target)) return
      this.open = false
    }
    document.addEventListener('click', this._onDocClick, { capture: true })
  },
  beforeDestroy() {
    document.removeEventListener('click', this._onDocClick, { capture: true })
  },
  methods: {
    toggleDivisions() {
      this.open = !this.open
    }
  }
}
</script>

<style scoped>
.navlink {
  @apply text-sm font-semibold text-white/80 hover:text-white transition;
}
.navlink.nuxt-link-exact-active,
.navlink.nuxt-link-active {
  @apply text-white;
}
.dd {
  @apply block rounded-xl px-3 py-2 text-sm text-white/80 hover:text-white hover:bg-white/5 transition;
}
.mnav {
  @apply block rounded-xl px-3 py-2 text-sm font-semibold text-white/85 hover:text-white hover:bg-white/5 transition;
}
</style>

