<template>
  <div :class="[centered ? 'mx-auto text-center' : '']">
    <div v-if="eyebrow" class="text-xs font-semibold tracking-widest text-gold-500/90 uppercase">
      {{ eyebrow }}
    </div>
    <component :is="as" class="mt-3 heading-page">
      <slot name="title">{{ title }}</slot>
    </component>
    <p v-if="subtitle" class="mt-4 text-lead">
      {{ subtitle }}
    </p>
    <div v-if="$slots.actions" class="mt-7 flex flex-col gap-3 sm:flex-row" :class="centered ? 'sm:justify-center' : ''">
      <slot name="actions" />
    </div>
  </div>
</template>

<script>
export default {
  name: 'PageHeader',
  props: {
    as: { type: String, default: 'h1' },
    eyebrow: { type: String, default: '' },
    title: { type: String, default: '' },
    subtitle: { type: String, default: '' },
    centered: { type: Boolean, default: false }
  }
}
</script>

