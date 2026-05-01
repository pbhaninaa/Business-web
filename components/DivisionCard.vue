<template>
  <NuxtLink
    :to="to"
    class="group card p-6 hover:bg-white/7 transition"
  >
    <div class="flex items-start justify-between gap-6">
      <div>
        <div class="inline-flex items-center gap-2 rounded-full border border-white/10 bg-white/5 px-3 py-1 text-xs font-semibold text-white/75">
          <span class="text-gold-500">{{ icon }}</span>
          {{ label }}
        </div>
        <div class="mt-4 text-lg font-semibold tracking-tight">
          {{ title }}
        </div>
        <div class="mt-2 text-sm text-white/70 leading-relaxed">
          {{ description }}
        </div>
      </div>
      <div class="shrink-0 rounded-xl border border-white/10 bg-navy-900/40 px-3 py-2 text-sm text-white/70 group-hover:text-white transition">
        →
      </div>
    </div>
  </NuxtLink>
</template>

<script>
export default {
  name: 'DivisionCard',
  props: {
    to: { type: String, required: true },
    icon: { type: String, default: '◆' },
    label: { type: String, default: 'Division' },
    title: { type: String, required: true },
    description: { type: String, required: true }
  }
}
</script>

