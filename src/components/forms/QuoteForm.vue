<script setup lang="ts">
import { computed, ref, watch } from 'vue'
import { useDivisions } from '@/composables/useDivisions'
import type { DivisionKey } from '@/config/features'

const props = defineProps<{
  initialDivision?: DivisionKey | ''
}>()

const { enabledDivisions } = useDivisions()

const division = ref<DivisionKey | ''>(props.initialDivision || '')
const service = ref('')
const location = ref('')
const budget = ref('')
const timeline = ref('')
const message = ref('')
const fileName = ref('')
const submitted = ref(false)

const selectedDivision = computed(() =>
  enabledDivisions.value.find((d) => d.key === division.value),
)

const serviceOptions = computed(() => selectedDivision.value?.services || [])

watch(division, () => {
  service.value = ''
})

watch(
  () => props.initialDivision,
  (v) => {
    if (v) division.value = v
  },
)

function onFile(files: File[] | File | null) {
  const f = Array.isArray(files) ? files[0] : files
  fileName.value = f?.name || ''
}

function submit() {
  submitted.value = true
}
</script>

<template>
  <v-card class="pa-6 pa-md-8" variant="flat" border>
    <div class="text-h6 font-weight-bold mb-2">Request a quote</div>
    <p class="text-body-2 text-medium-emphasis mb-6">
      Choose a division and service. We’ll route your request to the right SPHILA team.
    </p>

    <v-form @submit.prevent="submit">
      <v-row>
        <v-col cols="12" md="6">
          <v-select
            v-model="division"
            :items="enabledDivisions"
            item-title="name"
            item-value="key"
            label="Division"
            required
          />
        </v-col>
        <v-col cols="12" md="6">
          <v-select
            v-model="service"
            :items="serviceOptions"
            item-title="name"
            item-value="id"
            label="Service"
            :disabled="!division"
            required
          />
        </v-col>
        <v-col cols="12" md="6">
          <v-text-field v-model="location" label="Location" required />
        </v-col>
        <v-col cols="12" md="6">
          <v-select
            v-model="budget"
            :items="['Under R50k', 'R50k – R250k', 'R250k – R1m', 'R1m+']"
            label="Budget"
          />
        </v-col>
        <v-col cols="12" md="6">
          <v-select
            v-model="timeline"
            :items="['ASAP', '1–4 weeks', '1–3 months', 'Flexible']"
            label="Timeline"
          />
        </v-col>
        <v-col cols="12" md="6">
          <v-file-input label="Attachment" prepend-icon="" prepend-inner-icon="mdi-paperclip" @update:model-value="onFile" />
        </v-col>
        <v-col cols="12">
          <v-textarea v-model="message" label="Message" rows="4" required />
        </v-col>
      </v-row>

      <div class="d-flex flex-wrap align-center ga-3 mt-2">
        <v-btn type="submit" color="primary" size="large">Submit request</v-btn>
        <span v-if="fileName" class="text-caption text-medium-emphasis">Attached: {{ fileName }}</span>
      </div>

      <v-alert v-if="submitted" type="success" variant="tonal" class="mt-5">
        Thanks — your quote request is ready to send. Wire this form to your email/API endpoint when you’re ready.
      </v-alert>
    </v-form>
  </v-card>
</template>
