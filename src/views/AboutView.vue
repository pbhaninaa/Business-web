<script setup lang="ts">
import HeroBanner from '@/components/common/HeroBanner.vue'
import SectionTitle from '@/components/common/SectionTitle.vue'
import { company } from '@/config/company'
import { whyChooseUs } from '@/config/content'
import { useDivisions } from '@/composables/useDivisions'

const { enabledDivisions } = useDivisions()
</script>

<template>
  <div>
    <HeroBanner
      eyebrow="Company"
      title="About SPHILA Group"
      :subtitle="company.description"
      image="https://images.unsplash.com/photo-1497366754035-f200968a6e72?auto=format&fit=crop&w=1600&q=80"
      :min-height="'48vh'"
    />

    <section class="container-pad section-pad">
      <SectionTitle
        eyebrow="Mission"
        title="Build durable businesses that protect, serve and grow"
        subtitle="We operate across essential sectors with strong governance, practical operations, and platforms that make performance measurable."
      />

      <v-row class="mt-10">
        <v-col cols="12" md="4">
          <v-card class="pa-6 h-100" border variant="flat">
            <div class="text-primary font-weight-bold mb-2">Mission</div>
            <p class="text-body-2 text-medium-emphasis mb-0">
              Create value through security, systems, hospitality and training — with people and communities at the centre.
            </p>
          </v-card>
        </v-col>
        <v-col cols="12" md="4">
          <v-card class="pa-6 h-100" border variant="flat">
            <div class="text-primary font-weight-bold mb-2">Values</div>
            <p class="text-body-2 text-medium-emphasis mb-0">
              Integrity, accountability, service excellence and continuous improvement — measured in real-world results.
            </p>
          </v-card>
        </v-col>
        <v-col cols="12" md="4">
          <v-card class="pa-6 h-100" border variant="flat">
            <div class="text-primary font-weight-bold mb-2">Focus</div>
            <p class="text-body-2 text-medium-emphasis mb-0">
              Currently enabled: {{ enabledDivisions.map((d) => d.shortName).join(', ') || 'None' }}.
            </p>
          </v-card>
        </v-col>
      </v-row>

      <SectionTitle class="mt-16" eyebrow="Why SPHILA" title="What sets us apart" />
      <v-row class="mt-8">
        <v-col v-for="item in whyChooseUs" :key="item.title" cols="12" sm="6">
          <v-card class="pa-5 h-100" border variant="flat">
            <v-icon :icon="item.icon" color="primary" class="mb-2" />
            <div class="font-weight-bold mb-1">{{ item.title }}</div>
            <p class="text-body-2 text-medium-emphasis mb-0">{{ item.description }}</p>
          </v-card>
        </v-col>
      </v-row>
    </section>
  </div>
</template>
