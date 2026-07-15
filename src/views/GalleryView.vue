<script setup lang="ts">
import { computed, ref } from 'vue'
import SectionTitle from '@/components/common/SectionTitle.vue'
import GalleryCard from '@/components/cards/GalleryCard.vue'
import { useDivisions } from '@/composables/useDivisions'

const { enabledDivisions, enabledGallery } = useDivisions()
const divisionFilter = ref('')
const typeFilter = ref('')

const types = ['image', 'video', 'before-after', 'event', 'project']

const filtered = computed(() =>
  enabledGallery.value.filter((g) => {
    const dOk = !divisionFilter.value || g.divisionKey === divisionFilter.value
    const tOk = !typeFilter.value || g.type === typeFilter.value
    return dOk && tOk
  }),
)
</script>

<template>
  <div class="container-pad section-pad">
    <SectionTitle eyebrow="Gallery" title="Visual stories from across the group" />

    <v-row class="mt-8">
      <v-col cols="12" md="4">
        <v-select
          v-model="divisionFilter"
          clearable
          label="Division"
          :items="enabledDivisions"
          item-title="name"
          item-value="key"
        />
      </v-col>
      <v-col cols="12" md="4">
        <v-select v-model="typeFilter" clearable label="Type" :items="types" />
      </v-col>
    </v-row>

    <div class="masonry mt-4">
      <GalleryCard
        v-for="g in filtered"
        :key="g.id"
        :title="g.title"
        :image="g.image"
        :type="g.type"
      />
    </div>
  </div>
</template>

<style scoped>
.masonry {
  columns: 1;
  column-gap: 1rem;
}

@media (min-width: 700px) {
  .masonry {
    columns: 2;
  }
}

@media (min-width: 1100px) {
  .masonry {
    columns: 3;
  }
}

.masonry > * {
  break-inside: avoid;
  margin-bottom: 1rem;
  display: block;
}
</style>
