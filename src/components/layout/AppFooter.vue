<script setup lang="ts">
import { company } from '@/config/company'
import { footerNav } from '@/config/navigation'
import { useDivisions } from '@/composables/useDivisions'

const { enabledPlatforms } = useDivisions()
</script>

<template>
  <footer class="app-footer">
    <div class="container-pad section-pad">
      <v-row>
        <v-col cols="12" md="5">
          <div class="d-flex align-center ga-3 mb-3">
            <span class="brand-mark">SG</span>
            <div>
              <div class="text-h6 font-weight-bold">{{ company.legalName }}</div>
              <div class="text-body-2 text-medium-emphasis">{{ company.tagline }}</div>
            </div>
          </div>
          <p class="text-body-2 text-medium-emphasis mb-0">{{ company.description }}</p>
        </v-col>

        <v-col cols="6" md="2">
          <div class="footer-title">Explore</div>
          <RouterLink
            v-for="item in footerNav"
            :key="item.to"
            class="footer-link"
            :to="item.to"
          >
            {{ item.label }}
          </RouterLink>
        </v-col>

        <v-col cols="6" md="2">
          <div class="footer-title">Platforms</div>
          <a
            v-for="p in enabledPlatforms"
            :key="p.id"
            class="footer-link"
            :href="p.url"
            target="_blank"
            rel="noopener noreferrer"
          >
            {{ p.shortName }}
          </a>
        </v-col>

        <v-col cols="12" md="3">
          <div class="footer-title">Contact</div>
          <div class="text-body-2 mb-1">{{ company.address.line1 }}</div>
          <div class="text-body-2 text-medium-emphasis mb-3">{{ company.address.line2 }}</div>
          <a class="footer-link" :href="`mailto:${company.contacts.email}`">{{ company.contacts.email }}</a>
          <div class="text-caption text-medium-emphasis mt-3">{{ company.hours.weekdays }}</div>
        </v-col>
      </v-row>

      <v-divider class="my-8" />

      <div class="text-caption text-medium-emphasis">
        © {{ new Date().getFullYear() }} {{ company.legalName }}. All rights reserved.
      </div>
    </div>
  </footer>
</template>

<style scoped>
.app-footer {
  background: rgb(var(--v-theme-surface));
  border-top: 1px solid rgba(148, 163, 184, 0.2);
  padding-bottom: env(safe-area-inset-bottom, 0px);
}

.brand-mark {
  width: 44px;
  height: 44px;
  border-radius: 14px;
  display: grid;
  place-items: center;
  background: linear-gradient(135deg, #0d9488, #0369a1);
  color: white;
  font-family: var(--font-display);
  font-weight: 800;
  flex-shrink: 0;
  box-shadow: 0 10px 22px rgba(13, 148, 136, 0.25);
}

.footer-title {
  font-weight: 700;
  margin-bottom: 0.85rem;
}

.footer-link {
  display: block;
  color: inherit;
  opacity: 0.75;
  margin-bottom: 0.45rem;
  font-size: 0.92rem;
}

.footer-link:hover {
  opacity: 1;
  color: rgb(var(--v-theme-primary));
}
</style>
