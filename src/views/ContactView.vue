<script setup lang="ts">
import SectionTitle from '@/components/common/SectionTitle.vue'
import ContactForm from '@/components/forms/ContactForm.vue'
import { company } from '@/config/company'
import { useDivisions } from '@/composables/useDivisions'

const { enabledPlatforms } = useDivisions()
</script>

<template>
  <div class="container-pad section-pad">
    <SectionTitle
      eyebrow="Contact"
      title="Talk to SPHILA"
      subtitle="Ask about our live platforms or a custom Systems project."
    />

    <v-row class="mt-10">
      <v-col cols="12" lg="7">
        <ContactForm />
      </v-col>
      <v-col cols="12" lg="5">
        <v-card class="pa-6 mb-4" variant="flat" border>
          <div class="text-h6 font-weight-bold mb-4">Contact details</div>
          <div class="mb-3">
            <div class="font-weight-bold">{{ company.legalName }}</div>
            <div class="text-body-2 text-medium-emphasis">{{ company.address.line1 }}</div>
            <div class="text-body-2 text-medium-emphasis">{{ company.address.line2 }}</div>
          </div>
          <a class="d-block mb-2" :href="`mailto:${company.contacts.email}`">{{ company.contacts.email }}</a>
          <div class="text-caption text-medium-emphasis mt-3">{{ company.hours.weekdays }}</div>
        </v-card>

        <v-card class="pa-6" variant="flat" border>
          <div class="text-h6 font-weight-bold mb-4">Live platforms</div>
          <a
            v-for="p in enabledPlatforms"
            :key="p.id"
            class="d-block mb-3"
            :href="p.url"
            target="_blank"
            rel="noopener noreferrer"
          >
            {{ p.name }}
            <v-icon icon="mdi-open-in-new" size="16" class="ml-1" />
          </a>
        </v-card>
      </v-col>
    </v-row>
  </div>
</template>

<style scoped>
a {
  color: inherit;
  overflow-wrap: anywhere;
}
a:hover {
  color: rgb(var(--v-theme-primary));
}
</style>
