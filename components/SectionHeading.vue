<template>
  <div>
    <div v-if="eyebrow" class="text-xs font-semibold tracking-widest text-gold-500/90 uppercase">
      {{ eyebrow }}
    </div>
    <h2 class="mt-3 text-2xl font-semibold tracking-tight sm:text-3xl">
      <slot name="title">{{ title }}</slot>
    </h2>
    <p v-if="subtitle" class="mt-3 text-sm leading-relaxed text-white/70 sm:text-base">
      {{ subtitle }}
    </p>
  </div>
</template>

<script>
export default {
  name: 'SectionHeading',
  props: {
    eyebrow: { type: String, default: '' },
    title: { type: String, default: '' },
    subtitle: { type: String, default: '' }
  }
}
</script>

