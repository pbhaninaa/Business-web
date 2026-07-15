<script setup lang="ts">
import { computed } from 'vue'
import { useRoute } from 'vue-router'
import HeroBanner from '@/components/common/HeroBanner.vue'
import SectionTitle from '@/components/common/SectionTitle.vue'
import ServiceCard from '@/components/cards/ServiceCard.vue'
import PlatformCard from '@/components/cards/PlatformCard.vue'
import FAQAccordion from '@/components/common/FAQAccordion.vue'
import QuoteForm from '@/components/forms/QuoteForm.vue'
import TestimonialCard from '@/components/cards/TestimonialCard.vue'
import GalleryCard from '@/components/cards/GalleryCard.vue'
import ProjectCard from '@/components/cards/ProjectCard.vue'
import { useDivisions } from '@/composables/useDivisions'

const route = useRoute()
const {
  getDivisionBySlug,
  enabledTestimonials,
  enabledGallery,
  enabledProjects,
  enabledPlatforms,
} = useDivisions()

const division = computed(() => getDivisionBySlug(String(route.params.slug || '')))

const testimonials = computed(() =>
  enabledTestimonials.value.filter((t) => !t.divisionKey || t.divisionKey === division.value?.key),
)

const galleryItems = computed(() =>
  enabledGallery.value.filter((g) => g.divisionKey === division.value?.key),
)

const projectItems = computed(() =>
  enabledProjects.value.filter((p) => p.divisionKey === division.value?.key),
)

const platforms = computed(() =>
  enabledPlatforms.value.filter((p) => p.divisionKey === division.value?.key),
)
</script>

<template>
  <div v-if="division">
    <HeroBanner
      :eyebrow="'Division'"
      :title="division.name"
      :subtitle="division.description"
      :image="division.heroImage"
    >
      <template #actions>
        <v-btn to="/quote" color="primary" size="large">Request Quote</v-btn>
        <v-btn to="/contact" variant="outlined" color="white" size="large">Contact</v-btn>
      </template>
    </HeroBanner>

    <section class="container-pad section-pad">
      <SectionTitle eyebrow="Overview" :title="`About ${division.shortName}`" :subtitle="division.overview" />
    </section>

    <section v-if="platforms.length" class="container-pad pb-16">
      <SectionTitle
        eyebrow="Live platforms"
        title="Hosted products"
        subtitle="Production systems you can open now."
      />
      <v-row class="mt-8">
        <v-col v-for="p in platforms" :key="p.id" cols="12" md="4">
          <PlatformCard :platform="p" />
        </v-col>
      </v-row>
    </section>

    <section class="container-pad pb-16">
      <SectionTitle eyebrow="Services" title="What this division delivers" />
      <v-row class="mt-8">
        <v-col v-for="s in division.services" :key="s.id" cols="12" sm="6" md="4">
          <ServiceCard :icon="s.icon" :name="s.name" :description="s.description" />
        </v-col>
      </v-row>
    </section>

    <section class="container-pad pb-16">
      <SectionTitle eyebrow="Industries" title="Where we operate" />
      <div class="d-flex flex-wrap ga-2 mt-6">
        <v-chip v-for="i in division.industries" :key="i" color="primary" variant="tonal">{{ i }}</v-chip>
      </div>
    </section>

    <section v-if="galleryItems.length" class="container-pad pb-16">
      <SectionTitle eyebrow="Gallery" title="Visual highlights" />
      <v-row class="mt-8">
        <v-col v-for="g in galleryItems" :key="g.id" cols="12" sm="6" md="4">
          <GalleryCard :title="g.title" :image="g.image" :type="g.type" />
        </v-col>
      </v-row>
    </section>

    <section v-if="projectItems.length" class="container-pad pb-16">
      <SectionTitle eyebrow="Projects" title="Related work" />
      <v-row class="mt-8">
        <v-col v-for="p in projectItems" :key="p.id" cols="12" md="4">
          <ProjectCard :title="p.title" :summary="p.summary" :image="p.image" :meta="p.industry" />
        </v-col>
      </v-row>
    </section>

    <section class="container-pad pb-16">
      <SectionTitle eyebrow="FAQs" title="Common questions" />
      <div class="mt-6" style="max-width: 880px">
        <FAQAccordion :items="division.faqs" />
      </div>
    </section>

    <section v-if="testimonials.length" class="container-pad pb-16">
      <SectionTitle eyebrow="Testimonials" title="Client feedback" />
      <v-row class="mt-8">
        <v-col v-for="t in testimonials" :key="t.id" cols="12" md="4">
          <TestimonialCard :quote="t.quote" :author="t.author" :role="t.role" />
        </v-col>
      </v-row>
    </section>

    <section class="container-pad pb-16">
      <QuoteForm :initial-division="division.key" />
    </section>
  </div>
</template>
