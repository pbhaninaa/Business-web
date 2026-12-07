<script setup lang="ts">
import HeroBanner from '@/components/common/HeroBanner.vue'
import SectionTitle from '@/components/common/SectionTitle.vue'
import Reveal from '@/components/common/Reveal.vue'
import PlatformCard from '@/components/cards/PlatformCard.vue'
import { useDivisions } from '@/composables/useDivisions'

const { enabledPlatforms } = useDivisions()
</script>

<template>
  <div class="platforms-page">
    <HeroBanner
      brand="SPHILA"
      eyebrow="Live platforms"
      title="Products you can open today"
      subtitle="Four production systems from SPHILA Systems — read what each one does, the benefits, then open it live."
      image="https://images.unsplash.com/photo-1461749280684-dccba630e2f6?auto=format&fit=crop&w=1800&q=80"
    >
      <template #actions>
        <v-btn to="/contact" color="primary" size="large" class="hero-btn">
          Talk to Systems
        </v-btn>
        <v-btn to="/divisions/systems" variant="outlined" color="white" size="large" class="hero-btn hero-btn--ghost">
          About Systems
        </v-btn>
      </template>
    </HeroBanner>

    <section class="container-pad section-pad">
      <Reveal>
        <SectionTitle
          eyebrow="SPHILA Systems"
          title="Hosted products"
          subtitle="MarketPlace, ServiceHub, LendHand and ProductStore — description, benefits, and a live link for each."
        />
      </Reveal>
      <v-row class="mt-8 platforms-row">
        <v-col
          v-for="(p, i) in enabledPlatforms"
          :key="p.id"
          cols="12"
          sm="6"
          md="6"
        >
          <Reveal :delay="i * 90">
            <PlatformCard :platform="p" />
          </Reveal>
        </v-col>
      </v-row>
    </section>
  </div>
</template>

<style scoped>
.hero-btn {
  font-weight: 700 !important;
  letter-spacing: 0.01em;
}

.hero-btn--ghost {
  border-width: 1.5px !important;
  backdrop-filter: blur(8px);
  background: rgba(255, 255, 255, 0.08) !important;
}

.platforms-row {
  perspective: 1200px;
}
</style>
