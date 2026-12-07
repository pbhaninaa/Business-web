<script setup lang="ts">
import HeroBanner from '@/components/common/HeroBanner.vue'
import SectionTitle from '@/components/common/SectionTitle.vue'
import Reveal from '@/components/common/Reveal.vue'
import PlatformCard from '@/components/cards/PlatformCard.vue'
import DivisionCard from '@/components/cards/DivisionCard.vue'
import { company } from '@/config/company'
import { hero } from '@/config/content'
import { useDivisions } from '@/composables/useDivisions'

const { enabledPlatforms, enabledDivisions } = useDivisions()
</script>

<template>
  <div class="home">
    <HeroBanner
      brand="SPHILA"
      :eyebrow="hero.eyebrow"
      :title="hero.title"
      :subtitle="hero.subtitle"
      :image="hero.image"
    >
      <template #actions>
        <v-btn to="/platforms" color="primary" size="large" class="hero-btn">
          View live platforms
        </v-btn>
        <v-btn to="/contact" variant="outlined" color="white" size="large" class="hero-btn hero-btn--ghost">
          Contact us
        </v-btn>
      </template>
    </HeroBanner>

    <section class="surface-band">
      <div class="container-pad section-pad">
        <Reveal>
          <SectionTitle
            eyebrow="SPHILA Group"
            title="Our divisions"
            :subtitle="company.description"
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
        <div class="mt-8 action-row">
          <v-btn to="/about" color="primary" size="large">About us</v-btn>
        </div>
      </div>
    </section>

    <section v-if="enabledPlatforms.length" class="mesh-band">
      <div class="container-pad section-pad">
        <Reveal>
          <SectionTitle
            eyebrow="Live platforms"
            title="Products you can open today"
            subtitle="Four production systems from SPHILA Systems — each with what it does and why it helps. Tap any one to visit it live."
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
            <Reveal :delay="(i % 3) * 90">
              <PlatformCard :platform="p" />
            </Reveal>
          </v-col>
        </v-row>
      </div>
    </section>

    <section class="container-pad pb-12 pb-md-16">
      <Reveal>
        <div class="cta-band">
          <div class="cta-copy">
            <div class="cta-title">Need a system built?</div>
            <p>
              Talk to SPHILA Systems about a custom build, an integration, or launching on one of our live platforms.
            </p>
          </div>
          <v-btn to="/contact" size="large" class="cta-btn">Contact us</v-btn>
        </div>
      </Reveal>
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

.cta-band {
  display: grid;
  gap: 1.25rem;
  align-items: center;
  padding: 1.75rem;
  border-radius: 28px;
  color: #fff;
  position: relative;
  overflow: hidden;
  transform-style: preserve-3d;
  background:
    radial-gradient(520px 180px at 100% 0%, rgba(186, 230, 253, 0.28), transparent 55%),
    linear-gradient(125deg, #0f766e 0%, #0d9488 42%, #0369a1 100%);
  box-shadow: 0 24px 48px rgba(15, 54, 61, 0.18);
}

.cta-band::after {
  content: '';
  position: absolute;
  right: -30px;
  top: -40px;
  width: 180px;
  height: 180px;
  border-radius: 28px;
  border: 1px solid rgba(255, 255, 255, 0.22);
  background: linear-gradient(145deg, rgba(255, 255, 255, 0.18), rgba(255, 255, 255, 0.02));
  transform: rotateX(48deg) rotateZ(-24deg);
  pointer-events: none;
}

.cta-title {
  font-family: var(--font-display);
  font-size: clamp(1.4rem, 3.5vw, 2rem);
  font-weight: 700;
  letter-spacing: -0.03em;
  margin-bottom: 0.45rem;
}

.cta-copy p {
  margin: 0;
  max-width: 42rem;
  opacity: 0.92;
  line-height: 1.55;
}

.cta-btn {
  background: #fff !important;
  color: #0f766e !important;
  font-weight: 700 !important;
}

@media (min-width: 900px) {
  .cta-band {
    grid-template-columns: 1fr auto;
    padding: 2.25rem 2.5rem;
  }
}
</style>
