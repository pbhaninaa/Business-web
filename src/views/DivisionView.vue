<script setup lang="ts">
import { computed } from 'vue'
import { useRoute } from 'vue-router'
import HeroBanner from '@/components/common/HeroBanner.vue'
import SectionTitle from '@/components/common/SectionTitle.vue'
import PlatformCard from '@/components/cards/PlatformCard.vue'
import ServiceCard from '@/components/cards/ServiceCard.vue'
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
        <v-btn to="/platforms" color="primary" size="large">Live platforms</v-btn>
        <v-btn to="/contact" variant="outlined" color="white" size="large">Contact</v-btn>
      </template>
    </HeroBanner>

    <section class="container-pad section-pad">
      <SectionTitle eyebrow="Overview" :title="`About ${division.shortName}`" :subtitle="division.overview" />
    </section>

    <section v-if="division.services.length" class="container-pad pb-10 pb-md-16">
      <SectionTitle
        eyebrow="What we offer"
        title="Services"
        subtitle="Each service includes a short description of what you get."
      />
      <v-row class="mt-6 mt-md-8">
        <v-col v-for="s in division.services" :key="s.id" cols="12" sm="6" md="4">
          <ServiceCard :icon="s.icon" :name="s.name" :description="s.description" />
        </v-col>
      </v-row>
    </section>

    <section v-if="platforms.length" class="container-pad pb-10 pb-md-16">
      <SectionTitle
        eyebrow="Live platforms"
        title="Hosted products"
        subtitle="Each live system includes a description, the benefits, and a link to open it in production."
      />
      <v-row class="mt-6 mt-md-8">
        <v-col v-for="p in platforms" :key="p.id" cols="12" sm="6" md="6">
          <PlatformCard :platform="p" />
        </v-col>
      </v-row>
    </section>

    <section class="container-pad pb-10 pb-md-16">
      <SectionTitle eyebrow="FAQs" title="Common questions" />
      <div class="mt-6 faq-wrap">
        <FAQAccordion :items="division.faqs" />
      </div>
    </section>

    <section class="container-pad pb-10 pb-md-16">
      <v-card class="systems-cta pa-6 pa-md-8" variant="flat">
        <div class="text-h6 font-weight-bold mb-2 font-display">Want to work with Systems?</div>
        <p class="text-body-2 mb-5" style="opacity: 0.9">
          Email us about a platform, an integration, or a custom build.
        </p>
        <v-btn to="/contact" color="white" class="text-primary" block>
          Contact SPHILA
        </v-btn>
      </v-card>
    </section>
  </div>
</template>

<style scoped>
.faq-wrap {
  max-width: 880px;
}

.systems-cta {
  color: #fff !important;
  border-radius: 24px !important;
  background: linear-gradient(125deg, #0f766e 0%, #0d9488 45%, #0369a1 100%) !important;
  box-shadow: 0 20px 40px rgba(15, 54, 61, 0.16);
}

@media (min-width: 600px) {
  .systems-cta .v-btn {
    max-width: 220px;
  }
}
</style>
