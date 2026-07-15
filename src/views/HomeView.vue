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
  <div class="home">
    <HeroBanner
      brand="SPHILA"
      :eyebrow="hero.eyebrow"
      :title="hero.title"
      :subtitle="hero.subtitle"
      :image="hero.image"
    >
      <template #actions>
        <v-btn href="#platforms" color="primary" size="large" class="hero-btn">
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
            title="Systems first. More divisions as we grow."
            :subtitle="company.description"
          />
          <div class="mt-8 action-row">
            <v-btn to="/about" color="primary" size="large">About us</v-btn>
            <v-btn
              v-if="systems"
              :to="`/divisions/${systems.slug}`"
              variant="outlined"
              color="primary"
              size="large"
            >
              SPHILA Systems
            </v-btn>
          </div>
        </Reveal>
      </div>
    </section>

    <section v-if="enabledPlatforms.length" id="platforms" class="mesh-band platforms-band">
      <div class="platforms-bg" aria-hidden="true" />
      <div class="container-pad section-pad platforms-content">
        <Reveal>
          <SectionTitle
            eyebrow="Live platforms"
            title="Products you can open today"
            subtitle="Three production systems from SPHILA Systems — tap any one to visit it live."
          />
        </Reveal>
        <v-row class="mt-8 platforms-row">
          <v-col
            v-for="(p, i) in enabledPlatforms"
            :key="p.id"
            cols="12"
            sm="6"
            md="4"
          >
            <Reveal :delay="i * 90">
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

.platforms-band {
  position: relative;
}

.platforms-bg {
  position: absolute;
  inset: 0;
  z-index: 0;
  background:
    linear-gradient(
      180deg,
      rgba(238, 246, 244, 0.92) 0%,
      rgba(15, 47, 53, 0.72) 42%,
      rgba(238, 246, 244, 0.94) 100%
    ),
    url('https://images.unsplash.com/photo-1542831371-29b0f74f9713?auto=format&fit=crop&w=1800&q=80')
      center / cover no-repeat;
}

.platforms-content {
  position: relative;
  z-index: 1;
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
