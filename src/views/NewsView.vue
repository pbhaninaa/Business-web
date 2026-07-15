<script setup lang="ts">
import { computed, ref } from 'vue'
import SectionTitle from '@/components/common/SectionTitle.vue'
import { useDivisions } from '@/composables/useDivisions'

const { enabledNews } = useDivisions()
const category = ref('')

const categories = ['Security', 'Technology', 'Hospitality', 'Training', 'Corporate']

const filtered = computed(() => {
  if (!category.value) return enabledNews.value
  return enabledNews.value.filter((n) => n.category === category.value)
})
</script>

<template>
  <div class="container-pad section-pad">
    <SectionTitle eyebrow="News" title="Insights and updates" />

    <div class="d-flex flex-wrap ga-2 mt-8 mb-6">
      <v-chip
        :variant="!category ? 'flat' : 'outlined'"
        :color="!category ? 'primary' : undefined"
        @click="category = ''"
      >
        All
      </v-chip>
      <v-chip
        v-for="c in categories"
        :key="c"
        :variant="category === c ? 'flat' : 'outlined'"
        :color="category === c ? 'primary' : undefined"
        @click="category = c"
      >
        {{ c }}
      </v-chip>
    </div>

    <v-row>
      <v-col v-for="n in filtered" :key="n.id" cols="12" md="6" lg="4">
        <v-card class="h-100" variant="flat" border>
          <v-img :src="n.image" height="180" cover />
          <v-card-text class="pa-5">
            <div class="text-caption text-primary font-weight-bold mb-2">
              {{ n.category }} · {{ n.date }}
            </div>
            <div class="text-h6 font-weight-bold mb-2">{{ n.title }}</div>
            <p class="text-body-2 text-medium-emphasis mb-0">{{ n.summary }}</p>
          </v-card-text>
        </v-card>
      </v-col>
    </v-row>
  </div>
</template>
