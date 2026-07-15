<script setup lang="ts">
import { ref } from 'vue'
import { company } from '@/config/company'

const name = ref('')
const email = ref('')
const phone = ref('')
const message = ref('')

function submit() {
  const subject = encodeURIComponent(`SPHILA enquiry from ${name.value || 'website'}`)
  const body = encodeURIComponent(
    [
      `Name: ${name.value}`,
      `Email: ${email.value}`,
      phone.value ? `Phone: ${phone.value}` : '',
      '',
      message.value,
    ]
      .filter(Boolean)
      .join('\n'),
  )
  window.location.href = `mailto:${company.contacts.email}?subject=${subject}&body=${body}`
}
</script>

<template>
  <v-card class="pa-4 pa-sm-6 pa-md-8" variant="flat" border>
    <div class="text-h6 font-weight-bold mb-2">Send a message</div>
    <p class="text-body-2 text-medium-emphasis mb-6">
      Opens your email app with the message ready to send to {{ company.contacts.email }}.
    </p>
    <v-form @submit.prevent="submit">
      <v-row>
        <v-col cols="12" md="6"><v-text-field v-model="name" label="Full name" required /></v-col>
        <v-col cols="12" md="6"><v-text-field v-model="email" type="email" label="Your email" required /></v-col>
        <v-col cols="12" md="6"><v-text-field v-model="phone" label="Phone (optional)" /></v-col>
        <v-col cols="12"><v-textarea v-model="message" label="Message" rows="4" required /></v-col>
      </v-row>
      <v-btn type="submit" color="primary" size="large" block prepend-icon="mdi-email-fast-outline" class="submit-btn">
        Open email to send
      </v-btn>
    </v-form>
  </v-card>
</template>

<style scoped>
@media (min-width: 600px) {
  .submit-btn {
    max-width: 280px;
  }
}
</style>
