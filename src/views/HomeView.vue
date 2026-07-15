<script setup lang="ts">
import HeroBanner from '@/components/common/HeroBanner.vue'
import SectionTitle from '@/components/common/SectionTitle.vue'
import AnimatedCounter from '@/components/common/AnimatedCounter.vue'
import Reveal from '@/components/common/Reveal.vue'
import DivisionCard from '@/components/cards/DivisionCard.vue'
import PlatformCard from '@/components/cards/PlatformCard.vue'
import ServiceCard from '@/components/cards/ServiceCard.vue'
import ProjectCard from '@/components/cards/ProjectCard.vue'
import TestimonialCard from '@/components/cards/TestimonialCard.vue'
import { company } from '@/config/company'
import { hero, industries, partners, stats, whyChooseUs } from '@/config/content'
import { useDivisions } from '@/composables/useDivisions'
import { divisions } from '@/config/divisions'

const {
  enabledDivisions,
  enabledServices,
  enabledPlatforms,
  enabledProjects,
  enabledTestimonials,
} = useDivisions()

function divisionName(key: string) {
  return divisions[key as keyof typeof divisions]?.shortName || key
}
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
        <v-btn :to="hero.primaryCta.to" color="primary" size="large">{{ hero.primaryCta.label }}</v-btn>
        <v-btn :to="hero.secondaryCta.to" variant="outlined" color="white" size="large">
          {{ hero.secondaryCta.label }}
        </v-btn>
      </template>
    </HeroBanner>

    <section class="container-pad section-pad">
      <Reveal>
        <v-row>
          <v-col v-for="s in stats" :key="s.id" cols="6" md="3">
            <v-card class="pa-5 text-center h-100" variant="flat" border>
              <AnimatedCounter :value="s.value" :suffix="s.suffix" />
              <div class="text-body-2 text-medium-emphasis mt-2">{{ s.label }}</div>
            </v-card>
          </v-col>
        </v-row>
      </Reveal>
    </section>

    <section class="container-pad pb-16">
      <Reveal>
        <SectionTitle
          eyebrow="About SPHILA"
          title="A holdings group built for long-term value"
          :subtitle="company.description"
        />
        <div class="mt-8">
          <v-btn to="/about" color="primary" variant="tonal">Learn more about us</v-btn>
        </div>
      </Reveal>
    </section>

    <section id="divisions" class="container-pad pb-16">
      <Reveal>
        <SectionTitle
          eyebrow="Divisions"
          title="Specialised businesses. One SPHILA standard."
          subtitle="Currently live: SPHILA Systems. Other divisions will appear here as they launch."
        />
        <v-row class="mt-8">
          <v-col v-for="d in enabledDivisions" :key="d.key" cols="12" md="6" lg="4">
            <DivisionCard :division="d" />
          </v-col>
        </v-row>
      </Reveal>
    </section>

    <section v-if="enabledPlatforms.length" id="platforms" class="container-pad pb-16">
      <Reveal>
        <SectionTitle
          eyebrow="Live platforms"
          title="SPHILA Systems products you can use today"
          subtitle="Hosted SaaS platforms from SPHILA Systems — visit any product below."
        />
        <v-row class="mt-8">
          <v-col v-for="p in enabledPlatforms" :key="p.id" cols="12" md="4">
            <PlatformCard :platform="p" />
          </v-col>
        </v-row>
      </Reveal>
    </section>

    <section class="container-pad pb-16">
      <Reveal>
        <SectionTitle
          eyebrow="Services"
          title="What we deliver"
          subtitle="Capabilities from our currently live Systems division."
        />
        <v-row class="mt-8">
          <v-col
            v-for="s in enabledServices.slice(0, 8)"
            :key="`${s.divisionKey}-${s.id}`"
            cols="12"
            sm="6"
            md="3"
          >
            <ServiceCard
              :icon="s.icon"
              :name="s.name"
              :description="s.description"
              :meta="s.divisionName"
            />
          </v-col>
        </v-row>
        <div class="mt-6">
          <v-btn to="/services" variant="outlined" color="primary">View all services</v-btn>
        </div>
      </Reveal>
    </section>

    <section class="container-pad pb-16">
      <Reveal>
        <SectionTitle eyebrow="Why choose us" title="A partner that thinks in systems" />
        <v-row class="mt-8">
          <v-col v-for="item in whyChooseUs" :key="item.title" cols="12" sm="6" md="3">
            <v-card class="pa-5 h-100" variant="flat" border>
              <v-icon :icon="item.icon" color="primary" size="28" class="mb-3" />
              <div class="text-subtitle-1 font-weight-bold mb-2">{{ item.title }}</div>
              <p class="text-body-2 text-medium-emphasis mb-0">{{ item.description }}</p>
            </v-card>
          </v-col>
        </v-row>
      </Reveal>
    </section>

    <section class="container-pad pb-16">
      <Reveal>
        <SectionTitle eyebrow="Projects" title="Featured delivery highlights" />
        <v-row class="mt-8">
          <v-col v-for="p in enabledProjects.slice(0, 3)" :key="p.id" cols="12" md="4">
            <ProjectCard
              :title="p.title"
              :summary="p.summary"
              :image="p.image"
              :meta="`${divisionName(p.divisionKey)} · ${p.industry}`"
            />
          </v-col>
        </v-row>
      </Reveal>
    </section>

    <section class="container-pad pb-16">
      <Reveal>
        <SectionTitle eyebrow="Industries" title="Sectors we serve" />
        <div class="d-flex flex-wrap ga-2 mt-8">
          <v-chip v-for="i in industries" :key="i" color="primary" variant="tonal" size="large">
            {{ i }}
          </v-chip>
        </div>
      </Reveal>
    </section>

    <section class="container-pad pb-16">
      <Reveal>
        <SectionTitle eyebrow="Testimonials" title="Trusted by leaders who value clarity" />
        <v-row class="mt-8">
          <v-col v-for="t in enabledTestimonials" :key="t.id" cols="12" md="4">
            <TestimonialCard :quote="t.quote" :author="t.author" :role="t.role" />
          </v-col>
        </v-row>
      </Reveal>
    </section>

    <section class="container-pad pb-16">
      <Reveal>
        <SectionTitle eyebrow="Partners" title="Organisations we work with" align="center" />
        <div class="d-flex flex-wrap justify-center ga-3 mt-8">
          <v-chip v-for="p in partners" :key="p.id" size="large" variant="outlined">
            {{ p.name }}
          </v-chip>
        </div>
      </Reveal>
    </section>

    <section class="container-pad pb-16">
      <Reveal>
        <v-card class="pa-8 pa-md-10 cta" color="primary">
          <v-row align="center">
            <v-col cols="12" md="8">
              <div class="text-h5 text-md-h4 font-weight-bold mb-2">Ready to talk?</div>
              <p class="mb-0" style="opacity: 0.9">
                Tell us what you need — security, systems, hospitality or defence training.
              </p>
            </v-col>
            <v-col cols="12" md="4" class="d-flex justify-md-end ga-3 flex-wrap">
              <v-btn to="/quote" color="white" class="text-primary" size="large">Request Quote</v-btn>
              <v-btn to="/contact" variant="outlined" color="white" size="large">Contact</v-btn>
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
