<script setup lang="ts">
import HeroBanner from '@/components/common/HeroBanner.vue'
import SectionTitle from '@/components/common/SectionTitle.vue'
import { company } from '@/config/company'
import { useDivisions } from '@/composables/useDivisions'

const { enabledDivisions, enabledPlatforms } = useDivisions()
</script>

<template>
  <div>
    <HeroBanner
      eyebrow="Company"
      title="About SPHILA Group"
      :subtitle="company.description"
      image="https://images.unsplash.com/photo-1497366754035-f200968a6e72?auto=format&fit=crop&w=1600&q=80"
      :min-height="'42vh'"
    />

    <section class="container-pad section-pad">
      <SectionTitle
        eyebrow="Today"
        title="SPHILA Systems is live"
        subtitle="We are rolling out the wider group carefully. Right now the public site focuses on what you can actually use: our hosted Systems platforms."
      />

      <v-row class="mt-10">
        <v-col cols="12" md="6">
          <v-card class="pa-6 h-100" border variant="flat">
            <div class="text-primary font-weight-bold mb-2">Live division</div>
            <p class="text-body-2 text-medium-emphasis mb-0">
              {{ enabledDivisions.map((d) => d.name).join(', ') || 'None enabled yet' }}.
            </p>
          </v-card>
        </v-col>
        <v-col cols="12" md="6">
          <v-card class="pa-6 h-100" border variant="flat">
            <div class="text-primary font-weight-bold mb-2">Live platforms</div>
            <p class="text-body-2 text-medium-emphasis mb-0">
              {{ enabledPlatforms.map((p) => p.shortName).join(', ') }}.
            </p>
          </v-card>
        </v-col>
      </v-row>

      <div class="mt-10 d-flex flex-wrap ga-3">
        <v-btn to="/divisions/systems" color="primary">Explore Systems</v-btn>
        <v-btn to="/contact" variant="outlined" color="primary">Contact us</v-btn>
      </div>
    </section>
  </div>
</template>
