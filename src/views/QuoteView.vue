<script setup lang="ts">
import SectionTitle from '@/components/common/SectionTitle.vue'
import QuoteForm from '@/components/forms/QuoteForm.vue'
</script>

<template>
  <div class="container-pad section-pad">
    <SectionTitle
      eyebrow="Request Quote"
      title="Tell us what you need"
      subtitle="Select a division and service. Available options automatically follow the enabled-divisions config."
    />
    <div class="mt-10" style="max-width: 920px">
      <QuoteForm />
    </div>
  </div>
</template>
