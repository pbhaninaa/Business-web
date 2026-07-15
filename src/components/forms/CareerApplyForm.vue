<script setup lang="ts">
import { ref } from 'vue'
import { useDivisions } from '@/composables/useDivisions'

defineProps<{ vacancyTitle?: string }>()

const { enabledDivisions } = useDivisions()
const name = ref('')
const email = ref('')
const division = ref('')
const submitted = ref(false)

function submit() {
  submitted.value = true
}
</script>

<template>
  <v-card class="pa-6" variant="flat" border>
    <div class="text-h6 font-weight-bold mb-2">Apply online</div>
    <p class="text-body-2 text-medium-emphasis mb-5">
      {{ vacancyTitle ? `Applying for: ${vacancyTitle}` : 'Submit your CV for current or future roles.' }}
    </p>
    <v-form @submit.prevent="submit">
      <v-text-field v-model="name" label="Full name" class="mb-2" required />
      <v-text-field v-model="email" type="email" label="Email" class="mb-2" required />
      <v-select
        v-model="division"
        :items="enabledDivisions"
        item-title="name"
        item-value="key"
        label="Preferred division"
        class="mb-2"
      />
      <v-file-input label="Upload CV" prepend-icon="" prepend-inner-icon="mdi-file-upload" class="mb-4" />
      <v-btn type="submit" color="primary">Submit application</v-btn>
      <v-alert v-if="submitted" type="success" variant="tonal" class="mt-4">
        Application captured — connect to HR workflow when ready.
      </v-alert>
    </v-form>
  </v-card>
</template>
