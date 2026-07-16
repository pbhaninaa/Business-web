<script setup lang="ts">
import ContactForm from '@/components/forms/ContactForm.vue'
import Reveal from '@/components/common/Reveal.vue'
import { company } from '@/config/company'
import { useDivisions } from '@/composables/useDivisions'

const { enabledPlatforms } = useDivisions()
</script>

<template>
  <div class="contact-page">
    <section class="contact-hero">
      <div class="hero-glow" aria-hidden="true" />
      <div class="container-pad hero-inner">
        <Reveal>
          <div class="eyebrow">Contact</div>
          <h1 class="hero-title">Let’s talk Systems</h1>
          <p class="hero-sub">
            Questions about MarketPlace, ServiceHub, LendHand, ProductStore, or a custom build — we’ll get back to you.
          </p>
        </Reveal>
      </div>
    </section>

    <section class="container-pad contact-body">
      <div class="contact-grid">
        <Reveal>
          <div class="form-panel">
            <ContactForm />
          </div>
        </Reveal>

        <div class="side-stack">
          <Reveal :delay="80">
            <aside class="info-card">
              <div class="card-kicker">Direct email</div>
              <a class="email-link" :href="`mailto:${company.contacts.email}`">
                {{ company.contacts.email }}
                <v-icon icon="mdi-email-fast-outline" size="20" />
              </a>
              <p class="info-copy">
                Prefer to write yourself? Use the address above — same inbox the form opens.
              </p>
              <div class="meta-list">
                <div>
                  <span>Company</span>
                  <strong>{{ company.legalName }}</strong>
                </div>
                <div>
                  <span>Location</span>
                  <strong>{{ company.address.line1 }}, {{ company.address.line2 }}</strong>
                </div>
                <div>
                  <span>Hours</span>
                  <strong>{{ company.hours.weekdays }}</strong>
                </div>
              </div>
            </aside>
          </Reveal>

          <Reveal :delay="140">
            <aside class="platform-card-panel">
              <div class="card-kicker">Live platforms</div>
              <h2 class="panel-title">Jump into a product</h2>
              <a
                v-for="p in enabledPlatforms"
                :key="p.id"
                class="platform-row"
                :href="p.url"
                target="_blank"
                rel="noopener noreferrer"
              >
                <span class="platform-icon" aria-hidden="true">
                  <v-icon :icon="p.icon" size="20" />
                </span>
                <span class="platform-text">
                  <strong>{{ p.shortName }}</strong>
                  <small>{{ p.category }}</small>
                </span>
                <v-icon icon="mdi-open-in-new" size="16" class="platform-open" />
              </a>
            </aside>
          </Reveal>
        </div>
      </div>
    </section>
  </div>
</template>

<style scoped>
.contact-page {
  overflow: hidden;
}

.contact-hero {
  position: relative;
  padding: 3.5rem 0 2.5rem;
  background:
    radial-gradient(700px 280px at 10% 0%, rgba(13, 148, 136, 0.18), transparent 60%),
    radial-gradient(560px 240px at 90% 20%, rgba(3, 105, 161, 0.14), transparent 55%),
    linear-gradient(180deg, rgba(255, 255, 255, 0.55), rgba(244, 250, 249, 0.15));
  border-bottom: 1px solid rgba(13, 148, 136, 0.1);
}

.hero-glow {
  position: absolute;
  right: 8%;
  top: 10%;
  width: 180px;
  height: 180px;
  border-radius: 32px;
  border: 1px solid rgba(13, 148, 136, 0.18);
  background: linear-gradient(145deg, rgba(255, 255, 255, 0.55), rgba(13, 148, 136, 0.08));
  transform: rotateX(48deg) rotateZ(-18deg);
  opacity: 0.8;
  pointer-events: none;
}

.eyebrow {
  font-size: 0.72rem;
  font-weight: 700;
  letter-spacing: 0.14em;
  text-transform: uppercase;
  color: #0f766e;
  margin-bottom: 0.75rem;
}

.hero-title {
  margin: 0 0 0.75rem;
  font-family: var(--font-display);
  font-size: clamp(2rem, 6vw, 3.4rem);
  font-weight: 800;
  letter-spacing: -0.04em;
  line-height: 1.05;
  color: #0b1f2a;
}

.hero-sub {
  margin: 0;
  max-width: 36rem;
  color: rgba(11, 31, 42, 0.7);
  font-size: clamp(1rem, 2.8vw, 1.15rem);
  line-height: 1.55;
}

.contact-body {
  padding-block: 2rem 3.5rem;
}

@media (min-width: 960px) {
  .contact-body {
    padding-block: 2.75rem 5rem;
  }
}

.contact-grid {
  display: grid;
  gap: 1.25rem;
}

@media (min-width: 1024px) {
  .contact-grid {
    grid-template-columns: minmax(0, 1.35fr) minmax(280px, 0.85fr);
    gap: 1.5rem;
    align-items: start;
  }
}

.form-panel,
.info-card,
.platform-card-panel {
  border-radius: 28px;
  border: 1px solid rgba(13, 148, 136, 0.12);
  background:
    linear-gradient(165deg, rgba(255, 255, 255, 0.94), rgba(255, 255, 255, 0.78)),
    linear-gradient(135deg, rgba(13, 148, 136, 0.05), rgba(3, 105, 161, 0.04));
  box-shadow: 0 20px 44px rgba(15, 54, 61, 0.08);
}

.form-panel {
  padding: 1.35rem 1.25rem 1.45rem;
}

@media (min-width: 700px) {
  .form-panel {
    padding: 1.75rem 1.85rem 1.9rem;
  }
}

.side-stack {
  display: grid;
  gap: 1.15rem;
}

.info-card,
.platform-card-panel {
  padding: 1.35rem 1.25rem;
}

@media (min-width: 700px) {
  .info-card,
  .platform-card-panel {
    padding: 1.55rem 1.45rem;
  }
}

.card-kicker {
  font-size: 0.7rem;
  font-weight: 700;
  letter-spacing: 0.14em;
  text-transform: uppercase;
  color: #0f766e;
  margin-bottom: 0.7rem;
}

.email-link {
  display: inline-flex;
  align-items: center;
  gap: 0.5rem;
  font-family: var(--font-display);
  font-size: clamp(1.15rem, 3vw, 1.35rem);
  font-weight: 700;
  letter-spacing: -0.03em;
  color: #0b1f2a;
  overflow-wrap: anywhere;
  margin-bottom: 0.7rem;
}

.email-link:hover {
  color: #0f766e;
}

.info-copy {
  margin: 0 0 1.2rem;
  color: rgba(11, 31, 42, 0.65);
  line-height: 1.5;
  font-size: 0.94rem;
}

.meta-list {
  display: grid;
  gap: 0.85rem;
}

.meta-list div {
  display: grid;
  gap: 0.15rem;
}

.meta-list span {
  font-size: 0.72rem;
  font-weight: 700;
  letter-spacing: 0.08em;
  text-transform: uppercase;
  color: rgba(11, 31, 42, 0.45);
}

.meta-list strong {
  font-size: 0.95rem;
  font-weight: 650;
  color: #0b1f2a;
}

.panel-title {
  margin: 0 0 1rem;
  font-family: var(--font-display);
  font-size: 1.25rem;
  font-weight: 700;
  letter-spacing: -0.03em;
  color: #0b1f2a;
}

.platform-row {
  display: flex;
  align-items: center;
  gap: 0.75rem;
  padding: 0.75rem;
  margin: 0 -0.35rem 0.35rem;
  border-radius: 16px;
  color: inherit;
  transition: background 0.2s ease;
}

.platform-row:hover {
  background: rgba(13, 148, 136, 0.08);
}

.platform-icon {
  width: 42px;
  height: 42px;
  border-radius: 14px;
  display: grid;
  place-items: center;
  color: #0f766e;
  background: linear-gradient(145deg, rgba(13, 148, 136, 0.14), rgba(3, 105, 161, 0.1));
  flex-shrink: 0;
}

.platform-text {
  display: flex;
  flex-direction: column;
  min-width: 0;
  flex: 1;
  line-height: 1.2;
}

.platform-text strong {
  font-weight: 700;
}

.platform-text small {
  margin-top: 0.15rem;
  color: rgba(11, 31, 42, 0.5);
  font-size: 0.78rem;
  font-weight: 600;
}

.platform-open {
  color: rgba(11, 31, 42, 0.4);
}

@media (max-width: 700px) {
  .hero-glow {
    opacity: 0.35;
    right: -6%;
  }
}
</style>
