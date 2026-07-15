<script setup lang="ts">
import { computed, ref, watch } from 'vue'
import { useRoute, useRouter } from 'vue-router'
import SectionTitle from '@/components/common/SectionTitle.vue'
import { useDivisions } from '@/composables/useDivisions'
import { primaryNav } from '@/config/navigation'

const route = useRoute()
const router = useRouter()
const { enabledDivisions, enabledServices, enabledNews, enabledPlatforms } = useDivisions()

const q = ref(String(route.query.q || ''))

watch(
  () => route.query.q,
  (v) => {
    q.value = String(v || '')
  },
)

function runSearch() {
  router.replace({ name: 'search', query: q.value ? { q: q.value } : {} })
}

const needle = computed(() => q.value.trim().toLowerCase())

const pageHits = computed(() => {
  if (!needle.value) return []
  return primaryNav.filter(
    (p) =>
      p.label.toLowerCase().includes(needle.value) ||
      p.to.toLowerCase().includes(needle.value),
  )
})

const divisionHits = computed(() => {
  if (!needle.value) return []
  return enabledDivisions.value.filter(
    (d) =>
      d.name.toLowerCase().includes(needle.value) ||
      d.description.toLowerCase().includes(needle.value) ||
      d.services.some((s) => s.name.toLowerCase().includes(needle.value)),
  )
})

const serviceHits = computed(() => {
  if (!needle.value) return []
  return enabledServices.value.filter(
    (s) =>
      s.name.toLowerCase().includes(needle.value) ||
      s.description.toLowerCase().includes(needle.value),
  )
})

const newsHits = computed(() => {
  if (!needle.value) return []
  return enabledNews.value.filter(
    (n) =>
      n.title.toLowerCase().includes(needle.value) ||
      n.summary.toLowerCase().includes(needle.value) ||
      n.category.toLowerCase().includes(needle.value),
  )
})

const platformHits = computed(() => {
  if (!needle.value) return []
  return enabledPlatforms.value.filter(
    (p) =>
      p.name.toLowerCase().includes(needle.value) ||
      p.shortName.toLowerCase().includes(needle.value) ||
      p.description.toLowerCase().includes(needle.value) ||
      p.category.toLowerCase().includes(needle.value),
  )
})
</script>

<template>
  <div class="container-pad section-pad">
    <SectionTitle
      eyebrow="Search"
      title="Find pages, divisions and services"
      subtitle="Search only includes currently enabled divisions and their related content."
    />

    <form class="d-flex ga-2 mt-8" style="max-width: 640px" @submit.prevent="runSearch">
      <v-text-field v-model="q" hide-details placeholder="Search SPHILA..." prepend-inner-icon="mdi-magnify" />
      <v-btn type="submit" color="primary">Search</v-btn>
    </form>

    <template v-if="needle">
      <section class="mt-10">
        <div class="text-h6 font-weight-bold mb-3">Pages</div>
        <div v-if="!pageHits.length" class="text-medium-emphasis">No page matches.</div>
        <RouterLink v-for="p in pageHits" :key="p.to" class="result" :to="p.to">{{ p.label }}</RouterLink>
      </section>

      <section class="mt-8">
        <div class="text-h6 font-weight-bold mb-3">Divisions</div>
        <div v-if="!divisionHits.length" class="text-medium-emphasis">No division matches.</div>
        <RouterLink
          v-for="d in divisionHits"
          :key="d.key"
          class="result"
          :to="`/divisions/${d.slug}`"
        >
          {{ d.name }}
        </RouterLink>
      </section>

      <section class="mt-8">
        <div class="text-h6 font-weight-bold mb-3">Services</div>
        <div v-if="!serviceHits.length" class="text-medium-emphasis">No service matches.</div>
        <div v-for="s in serviceHits" :key="`${s.divisionKey}-${s.id}`" class="result-block">
          <div class="font-weight-bold">{{ s.name }}</div>
          <div class="text-caption text-medium-emphasis">{{ s.divisionName }}</div>
        </div>
      </section>

      <section class="mt-8">
        <div class="text-h6 font-weight-bold mb-3">Platforms</div>
        <div v-if="!platformHits.length" class="text-medium-emphasis">No platform matches.</div>
        <a
          v-for="p in platformHits"
          :key="p.id"
          class="result"
          :href="p.url"
          target="_blank"
          rel="noopener noreferrer"
        >
          {{ p.name }}
        </a>
      </section>

      <section class="mt-8">
        <div class="text-h6 font-weight-bold mb-3">News</div>
        <div v-if="!newsHits.length" class="text-medium-emphasis">No news matches.</div>
        <div v-for="n in newsHits" :key="n.id" class="result-block">
          <div class="font-weight-bold">{{ n.title }}</div>
          <div class="text-caption text-medium-emphasis">{{ n.category }}</div>
        </div>
      </section>
    </template>
  </div>
</template>

<style scoped>
.result,
.result-block {
  display: block;
  padding: 0.75rem 0;
  border-bottom: 1px solid rgba(148, 163, 184, 0.18);
  color: inherit;
}

.result:hover {
  color: rgb(var(--v-theme-primary));
}
</style>
