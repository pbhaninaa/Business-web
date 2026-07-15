<script setup lang="ts">
import { computed } from 'vue'
import { useRoute } from 'vue-router'
import HeroBanner from '@/components/common/HeroBanner.vue'
import SectionTitle from '@/components/common/SectionTitle.vue'
import PlatformCard from '@/components/cards/PlatformCard.vue'
import FAQAccordion from '@/components/common/FAQAccordion.vue'
import { useDivisions } from '@/composables/useDivisions'

const route = useRoute()
const { getDivisionBySlug, enabledPlatforms } = useDivisions()

const division = computed(() => getDivisionBySlug(String(route.params.slug || '')))

const platforms = computed(() =>
  enabledPlatforms.value.filter((p) => p.divisionKey === division.value?.key),
)
</script>

<template>
  <div v-if="division">
    <HeroBanner
      eyebrow="SPHILA Systems"
      :title="division.name"
      :subtitle="division.description"
      :image="division.heroImage"
    >
      <template #actions>
        <v-btn href="#platforms" color="primary" size="large">Live platforms</v-btn>
        <v-btn to="/contact" variant="outlined" color="white" size="large">Contact</v-btn>
      </template>
    </HeroBanner>

    <section class="container-pad section-pad">
      <SectionTitle eyebrow="Overview" :title="`About ${division.shortName}`" :subtitle="division.overview" />
    </section>

    <section v-if="platforms.length" id="platforms" class="container-pad pb-16">
      <SectionTitle
        eyebrow="Live platforms"
        title="Hosted products"
        subtitle="Open any product below — these are live production systems."
      />
      <v-row class="mt-8">
        <v-col v-for="p in platforms" :key="p.id" cols="12" md="4">
          <PlatformCard :platform="p" />
        </v-col>
      </v-row>
    </section>

    <section class="container-pad pb-16">
      <SectionTitle eyebrow="FAQs" title="Common questions" />
      <div class="mt-6" style="max-width: 880px">
        <FAQAccordion :items="division.faqs" />
      </div>
    </section>

    <section class="container-pad pb-16">
      <v-card class="pa-8" variant="flat" border>
        <div class="text-h6 font-weight-bold mb-2">Want to work with Systems?</div>
        <p class="text-body-2 text-medium-emphasis mb-5">
          Email us about a platform, an integration, or a custom build.
        </p>
        <v-btn to="/contact" color="primary">Contact SPHILA</v-btn>
      </v-card>
    </section>
  </div>
</template>
