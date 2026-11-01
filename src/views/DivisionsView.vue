<script setup lang="ts">
import SectionTitle from '@/components/common/SectionTitle.vue'
import Reveal from '@/components/common/Reveal.vue'
import DivisionCard from '@/components/cards/DivisionCard.vue'
import { useDivisions } from '@/composables/useDivisions'

const { enabledDivisions } = useDivisions()
</script>

<template>
  <section class="container-pad section-pad">
    <Reveal>
      <SectionTitle
        eyebrow="SPHILA Group"
        title="Our divisions"
        subtitle="Every SPHILA business in one place — pick a division to see its services."
      />
    </Reveal>
    <v-row class="mt-8">
      <v-col
        v-for="(d, i) in enabledDivisions"
        :key="d.key"
        cols="12"
        sm="6"
        md="4"
      >
        <Reveal :delay="(i % 3) * 90">
          <DivisionCard :division="d" />
        </Reveal>
      </v-col>
    </v-row>
  </section>
</template>
