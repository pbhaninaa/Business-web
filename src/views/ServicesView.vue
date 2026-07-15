<script setup lang="ts">
import { computed, ref } from 'vue'
import SectionTitle from '@/components/common/SectionTitle.vue'
import ServiceCard from '@/components/cards/ServiceCard.vue'
import { useDivisions } from '@/composables/useDivisions'

const { enabledDivisions, enabledServices } = useDivisions()
const divisionFilter = ref<string>('')

const filtered = computed(() => {
  if (!divisionFilter.value) return enabledServices.value
  return enabledServices.value.filter((s) => s.divisionKey === divisionFilter.value)
})
</script>

<template>
  <div class="container-pad section-pad">
    <SectionTitle
      eyebrow="Services"
      title="Services across SPHILA Group"
      subtitle="Filtered automatically to enabled divisions only."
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
      <v-col v-for="s in filtered" :key="`${s.divisionKey}-${s.id}`" cols="12" sm="6" md="4">
        <ServiceCard :icon="s.icon" :name="s.name" :description="s.description" :meta="s.divisionName" />
      </v-col>
    </v-row>
  </div>
</template>
