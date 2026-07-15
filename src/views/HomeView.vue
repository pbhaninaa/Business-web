<script setup lang="ts">
import { computed } from 'vue'
import HeroBanner from '@/components/common/HeroBanner.vue'
import SectionTitle from '@/components/common/SectionTitle.vue'
import Reveal from '@/components/common/Reveal.vue'
import PlatformCard from '@/components/cards/PlatformCard.vue'
import { company } from '@/config/company'
import { hero } from '@/config/content'
import { useDivisions } from '@/composables/useDivisions'

const { enabledPlatforms, enabledDivisions } = useDivisions()
const systems = computed(() => enabledDivisions.value.find((d) => d.key === 'systems'))
</script>

<template>
  <div>
    <HeroBanner
      :eyebrow="hero.eyebrow"
      :title="hero.title"
      :subtitle="hero.subtitle"
      :image="hero.image"
    >
      <template #actions>
        <v-btn href="#platforms" color="primary" size="large" class="mobile-full-btn">View live platforms</v-btn>
        <v-btn to="/contact" variant="outlined" color="white" size="large" class="mobile-full-btn">Contact us</v-btn>
      </template>
    </HeroBanner>

    <section class="container-pad section-pad">
      <Reveal>
        <SectionTitle
          eyebrow="SPHILA Group"
          title="Systems first. More divisions as we grow."
          :subtitle="company.description"
        />
        <div class="mt-8 action-row">
          <v-btn to="/about" color="primary" variant="tonal">About us</v-btn>
          <v-btn v-if="systems" :to="`/divisions/${systems.slug}`" variant="outlined" color="primary">
            SPHILA Systems
          </v-btn>
        </div>
      </Reveal>
    </section>

    <section v-if="enabledPlatforms.length" id="platforms" class="container-pad pb-10 pb-md-16">
      <Reveal>
        <SectionTitle
          eyebrow="Live platforms"
          title="Products you can open today"
          subtitle="Hosted SPHILA Systems platforms — each link takes you to the live product."
        />
        <v-row class="mt-6 mt-md-8">
          <v-col v-for="p in enabledPlatforms" :key="p.id" cols="12" sm="6" md="4">
            <PlatformCard :platform="p" />
          </v-col>
        </v-row>
      </Reveal>
    </section>

    <section class="container-pad pb-10 pb-md-16">
      <Reveal>
        <v-card class="pa-6 pa-md-10 cta" color="primary">
          <v-row align="center">
            <v-col cols="12" md="8">
              <div class="text-h6 text-md-h4 font-weight-bold mb-2">Need a system built?</div>
              <p class="mb-0 text-body-2 text-md-body-1" style="opacity: 0.9">
                Talk to SPHILA Systems about custom software, integrations, or getting started on a live platform.
              </p>
            </v-col>
            <v-col cols="12" md="4" class="d-flex justify-md-end">
              <v-btn to="/contact" color="white" class="text-primary" size="large" block>
                Contact us
              </v-btn>
            </v-col>
          </v-row>
        </v-card>
      </Reveal>
    </section>
  </div>
</template>

<style scoped>
.cta {
  color: white !important;
}
</style>
