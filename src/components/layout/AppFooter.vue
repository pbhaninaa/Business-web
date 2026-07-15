<script setup lang="ts">
import { ref } from 'vue'
import { company } from '@/config/company'
import { useDivisions } from '@/composables/useDivisions'

const { enabledDivisions } = useDivisions()
const email = ref('')
const signedUp = ref(false)

function submitNewsletter() {
  if (!email.value) return
  signedUp.value = true
  email.value = ''
}
</script>

<template>
  <footer class="app-footer">
    <div class="container-pad section-pad">
      <v-row>
        <v-col cols="12" md="4">
          <div class="d-flex align-center ga-3 mb-3">
            <span class="brand-mark">SG</span>
            <div>
              <div class="text-h6 font-weight-bold">{{ company.legalName }}</div>
              <div class="text-body-2 text-medium-emphasis">{{ company.tagline }}</div>
            </div>
          </div>
          <p class="text-body-2 text-medium-emphasis mb-4">{{ company.description }}</p>
          <div class="d-flex ga-2">
            <v-btn
              v-for="(url, key) in company.social"
              :key="key"
              :href="url"
              target="_blank"
              rel="noopener noreferrer"
              icon
              variant="tonal"
              size="small"
              :aria-label="String(key)"
            >
              <v-icon
                :icon="
                  key === 'linkedin'
                    ? 'mdi-linkedin'
                    : key === 'facebook'
                      ? 'mdi-facebook'
                      : key === 'x'
                        ? 'mdi-twitter'
                        : 'mdi-youtube'
                "
              />
            </v-btn>
          </div>
        </v-col>

        <v-col cols="6" sm="4" md="2">
          <div class="footer-title">Divisions</div>
          <RouterLink
            v-for="d in enabledDivisions"
            :key="d.key"
            class="footer-link"
            :to="`/divisions/${d.slug}`"
          >
            {{ d.shortName }}
          </RouterLink>
        </v-col>

        <v-col cols="6" sm="4" md="2">
          <div class="footer-title">Quick links</div>
          <RouterLink class="footer-link" to="/about">About</RouterLink>
          <RouterLink class="footer-link" to="/services">Services</RouterLink>
          <RouterLink class="footer-link" to="/projects">Projects</RouterLink>
          <RouterLink class="footer-link" to="/careers">Careers</RouterLink>
          <RouterLink class="footer-link" to="/news">News</RouterLink>
          <RouterLink class="footer-link" to="/quote">Request Quote</RouterLink>
        </v-col>

        <v-col cols="12" sm="4" md="4">
          <div class="footer-title">Contact</div>
          <div class="text-body-2 mb-1">{{ company.address.line1 }}</div>
          <div class="text-body-2 text-medium-emphasis mb-3">{{ company.address.line2 }}</div>
          <a class="footer-link" :href="`tel:${company.contacts.phone}`">{{ company.contacts.phone }}</a>
          <a class="footer-link" :href="`mailto:${company.contacts.email}`">{{ company.contacts.email }}</a>
          <div class="footer-title mt-4">Newsletter</div>
          <form class="d-flex ga-2" @submit.prevent="submitNewsletter">
            <v-text-field v-model="email" type="email" required hide-details density="compact" placeholder="you@example.com" />
            <v-btn type="submit" color="primary">Join</v-btn>
          </form>
          <div v-if="signedUp" class="text-caption text-medium-emphasis mt-2">
            Thanks — connect this form to your email provider when ready.
          </div>
        </v-col>
      </v-row>

      <v-divider class="my-8" />

      <div class="d-flex flex-column flex-sm-row justify-space-between ga-3 text-caption text-medium-emphasis">
        <div>© {{ new Date().getFullYear() }} {{ company.legalName }}. All rights reserved.</div>
        <div class="d-flex ga-4">
          <span>Privacy</span>
          <span>Terms</span>
          <span>POPIA</span>
        </div>
      </div>
    </div>
  </footer>
</template>

<style scoped>
.app-footer {
  background: rgb(var(--v-theme-surface));
  border-top: 1px solid rgba(148, 163, 184, 0.2);
}

.brand-mark {
  width: 44px;
  height: 44px;
  border-radius: 14px;
  display: grid;
  place-items: center;
  background: linear-gradient(135deg, rgb(var(--v-theme-primary)), rgb(var(--v-theme-secondary)));
  color: white;
  font-weight: 800;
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
  font-size: 0.9rem;
}

.footer-link:hover {
  opacity: 1;
  color: rgb(var(--v-theme-primary));
}
</style>
