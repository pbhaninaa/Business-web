<script setup lang="ts">
import { computed, ref } from 'vue'
import SectionTitle from '@/components/common/SectionTitle.vue'
import CareerApplyForm from '@/components/forms/CareerApplyForm.vue'
import { useDivisions } from '@/composables/useDivisions'
import { divisions } from '@/config/divisions'

const { enabledDivisions, enabledVacancies } = useDivisions()
const divisionFilter = ref('')
const selectedTitle = ref('')

const filtered = computed(() => {
  if (!divisionFilter.value) return enabledVacancies.value
  return enabledVacancies.value.filter((v) => v.divisionKey === divisionFilter.value)
})

function divisionLabel(key: string) {
  return divisions[key as keyof typeof divisions]?.name || key
}
</script>

<template>
  <div class="container-pad section-pad">
    <SectionTitle
      eyebrow="Careers"
      title="Build your career with SPHILA"
      subtitle="Filter vacancies by enabled division and apply online."
    />

    <v-select
      v-model="divisionFilter"
      class="mt-8"
      style="max-width: 360px"
      clearable
      label="Filter by division"
      :items="enabledDivisions"
      item-title="name"
      item-value="key"
    />

    <v-row class="mt-4">
      <v-col cols="12" lg="7">
        <v-card
          v-for="v in filtered"
          :key="v.id"
          class="pa-5 mb-4"
          variant="flat"
          border
        >
          <div class="text-caption text-primary font-weight-bold mb-1">
            {{ divisionLabel(v.divisionKey) }} · {{ v.type }}
          </div>
          <div class="text-h6 font-weight-bold">{{ v.title }}</div>
          <div class="text-body-2 text-medium-emphasis mb-3">{{ v.location }}</div>
          <p class="text-body-2 mb-4">{{ v.summary }}</p>
          <v-btn color="primary" variant="tonal" @click="selectedTitle = v.title">Apply</v-btn>
        </v-card>
        <v-alert v-if="!filtered.length" type="info" variant="tonal">
          No vacancies for this filter right now.
        </v-alert>
      </v-col>
      <v-col cols="12" lg="5">
        <CareerApplyForm :vacancy-title="selectedTitle" />
      </v-col>
    </v-row>
  </div>
</template>
