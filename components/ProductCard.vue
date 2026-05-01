<template>
  <div class="card h-full p-6 flex flex-col transition hover:bg-white/7">
    <div class="flex items-start justify-between gap-4">
      <div class="flex items-start gap-3 min-w-0">
        <div class="h-12 w-12 shrink-0 rounded-2xl bg-white/5 ring-1 ring-white/10 grid place-items-center">
          <span class="text-gold-500 font-extrabold text-lg leading-none">{{ icon }}</span>
        </div>
        <div class="min-w-0">
          <div class="text-base font-semibold tracking-tight leading-snug">
            {{ name }}
          </div>
          <div class="mt-1 text-xs text-white/60 truncate">
            {{ category }}
          </div>
        </div>
      </div>

      <div class="flex flex-wrap items-center justify-end gap-2">
        <span v-if="tag" class="badge">{{ tag }}</span>
        <span v-if="featured" class="badge badge-gold">Featured</span>
        <span v-if="demo" class="badge badge-green">Demo</span>
      </div>
    </div>

    <p class="mt-4 text-sm text-white/70 leading-relaxed line-clamp-3">
      {{ description }}
    </p>

    <div class="mt-auto pt-5">
      <div class="h-px bg-white/10 mb-4" />
      <div class="flex items-center justify-end gap-3">
        <a
          class="btn btn-primary w-full sm:w-auto sm:max-w-[160px]"
          :class="!canVisit ? 'pointer-events-none opacity-60' : ''"
          :href="canVisit ? visitUrl : undefined"
          target="_blank"
          rel="noopener noreferrer"
        >
          {{ canVisit ? 'Visit' : 'Link soon' }}
        </a>
        <NuxtLink class="btn btn-secondary w-full sm:w-auto sm:max-w-[160px]" :to="learnMoreTo">
          Details
        </NuxtLink>
      </div>
    </div>
  </div>
</template>

<script>
export default {
  name: 'ProductCard',
  props: {
    icon: { type: String, default: '⌁' },
    name: { type: String, required: true },
    description: { type: String, required: true },
    category: { type: String, required: true },
    visitUrl: { type: String, required: true },
    learnMoreTo: { type: String, required: true },
    featured: { type: Boolean, default: false },
    demo: { type: Boolean, default: false },
    tag: { type: String, default: '' }
  },
  computed: {
    canVisit() {
      if (!this.visitUrl) return false
      const url = String(this.visitUrl).trim()
      return url !== '#' && url !== ''
    }
  }
}
</script>

