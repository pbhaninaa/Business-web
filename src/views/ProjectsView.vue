<script setup lang="ts">
import SectionTitle from '@/components/common/SectionTitle.vue'
import ProjectCard from '@/components/cards/ProjectCard.vue'
import { useDivisions } from '@/composables/useDivisions'
import { divisions } from '@/config/divisions'

const { enabledProjects } = useDivisions()

function meta(key: string, industry: string) {
  return `${divisions[key as keyof typeof divisions]?.shortName || key} · ${industry}`
}
</script>

<template>
  <div class="container-pad section-pad">
    <SectionTitle
      eyebrow="Projects"
      title="Featured projects"
      subtitle="A selection of delivery highlights from enabled divisions."
    />
    <v-row class="mt-8">
      <v-col v-for="p in enabledProjects" :key="p.id" cols="12" md="6" lg="4">
        <ProjectCard
          :title="p.title"
          :summary="p.summary"
          :image="p.image"
          :meta="meta(p.divisionKey, p.industry)"
        />
      </v-col>
    </v-row>
  </div>
</template>
