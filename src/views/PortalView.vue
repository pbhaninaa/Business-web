<script setup lang="ts">
import SectionTitle from '@/components/common/SectionTitle.vue'
import { company } from '@/config/company'
</script>

<template>
  <div class="container-pad section-pad">
    <SectionTitle
      eyebrow="Client Portal"
      title="Secure client access"
      subtitle="Portal authentication will be connected to your identity provider. This page is ready as the entry point."
    />

    <v-card class="pa-8 mt-10" variant="flat" border style="max-width: 560px">
      <div class="text-h6 font-weight-bold mb-2">Coming online soon</div>
      <p class="text-body-2 text-medium-emphasis mb-6">
        Clients will sign in here for reports, bookings, tickets and account management across enabled SPHILA divisions.
      </p>
      <v-btn color="primary" disabled>Sign in</v-btn>
      <div class="text-caption text-medium-emphasis mt-4">
        Need help? Email <a :href="`mailto:${company.contacts.email}`">{{ company.contacts.email }}</a>
      </div>
    </v-card>
  </div>
</template>
