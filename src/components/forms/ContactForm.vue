<script setup lang="ts">
import { ref } from 'vue'

const name = ref('')
const email = ref('')
const phone = ref('')
const department = ref('')
const message = ref('')
const submitted = ref(false)

function submit() {
  submitted.value = true
}
</script>

<template>
  <v-card class="pa-6 pa-md-8" variant="flat" border>
    <div class="text-h6 font-weight-bold mb-6">Send a message</div>
    <v-form @submit.prevent="submit">
      <v-row>
        <v-col cols="12" md="6"><v-text-field v-model="name" label="Full name" required /></v-col>
        <v-col cols="12" md="6"><v-text-field v-model="email" type="email" label="Email" required /></v-col>
        <v-col cols="12" md="6"><v-text-field v-model="phone" label="Phone" /></v-col>
        <v-col cols="12" md="6">
          <v-select
            v-model="department"
            :items="['General', 'Sales', 'Careers', 'Emergency']"
            label="Department"
          />
        </v-col>
        <v-col cols="12"><v-textarea v-model="message" label="Message" rows="4" required /></v-col>
      </v-row>
      <v-btn type="submit" color="primary" size="large">Submit</v-btn>
      <v-alert v-if="submitted" type="success" variant="tonal" class="mt-5">
        Message captured — connect this form to your backend when ready.
      </v-alert>
    </v-form>
  </v-card>
</template>
