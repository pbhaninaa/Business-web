<script setup lang="ts">
import SectionTitle from '@/components/common/SectionTitle.vue'
import ContactForm from '@/components/forms/ContactForm.vue'
import { company } from '@/config/company'
import { departments } from '@/config/content'

const whatsappUrl = `https://wa.me/${company.contacts.whatsapp.replace(/\D/g, '')}`
</script>

<template>
  <div class="container-pad section-pad">
    <SectionTitle
      eyebrow="Contact"
      title="Talk to SPHILA Group"
      subtitle="Reach the right team quickly — sales, careers, general or emergency."
    />

    <v-row class="mt-10">
      <v-col cols="12" lg="7">
        <ContactForm />
      </v-col>
      <v-col cols="12" lg="5">
        <v-card class="pa-6 mb-4" variant="flat" border>
          <div class="text-h6 font-weight-bold mb-4">Company information</div>
          <div class="mb-3">
            <div class="font-weight-bold">{{ company.legalName }}</div>
            <div class="text-body-2 text-medium-emphasis">{{ company.address.line1 }}</div>
            <div class="text-body-2 text-medium-emphasis">{{ company.address.line2 }}</div>
          </div>
          <a class="d-block mb-2" :href="`tel:${company.contacts.phone}`">{{ company.contacts.phone }}</a>
          <a class="d-block mb-2" :href="`mailto:${company.contacts.email}`">{{ company.contacts.email }}</a>
          <v-btn :href="whatsappUrl" target="_blank" rel="noopener" color="success" class="mt-2" prepend-icon="mdi-whatsapp">
            WhatsApp
          </v-btn>
          <v-divider class="my-5" />
          <div class="text-caption text-medium-emphasis mb-1">{{ company.hours.weekdays }}</div>
          <div class="text-caption text-medium-emphasis mb-1">{{ company.hours.saturday }}</div>
          <div class="text-caption text-medium-emphasis mb-1">{{ company.hours.sunday }}</div>
          <div class="text-caption text-primary mt-2">{{ company.hours.emergencyNote }}</div>
        </v-card>

        <v-card class="pa-6 mb-4" variant="flat" border>
          <div class="text-h6 font-weight-bold mb-4">Departments</div>
          <div v-for="d in departments" :key="d.name" class="mb-4">
            <div class="font-weight-bold">{{ d.name }}</div>
            <a class="d-block text-body-2" :href="`mailto:${d.email}`">{{ d.email }}</a>
            <a class="d-block text-body-2" :href="`tel:${d.phone}`">{{ d.phone }}</a>
          </div>
        </v-card>

        <v-card class="overflow-hidden" variant="flat" border>
          <iframe
            title="SPHILA Group location map"
            :src="company.maps.embedUrl"
            width="100%"
            height="260"
            style="border: 0"
            loading="lazy"
            referrerpolicy="no-referrer-when-downgrade"
          />
        </v-card>
      </v-col>
    </v-row>
  </div>
</template>

<style scoped>
a {
  color: inherit;
}
a:hover {
  color: rgb(var(--v-theme-primary));
}
</style>
