<script setup lang="ts">
import { ref } from 'vue'
import { company } from '@/config/company'

const name = ref('')
const email = ref('')
const phone = ref('')
const topic = ref('General enquiry')
const message = ref('')

const topics = ['General enquiry', 'Live platforms', 'Custom software', 'Partnership']

function submit() {
  const subject = encodeURIComponent(`${topic.value} — SPHILA (${name.value || 'website'})`)
  const body = encodeURIComponent(
    [
      `Name: ${name.value}`,
      `Email: ${email.value}`,
      phone.value ? `Phone: ${phone.value}` : '',
      `Topic: ${topic.value}`,
      '',
      message.value,
    ]
      .filter(Boolean)
      .join('\n'),
  )
  window.location.href = `mailto:${company.contacts.email}?subject=${subject}&body=${body}`
}
</script>

<template>
  <form class="contact-form" @submit.prevent="submit">
    <div class="form-intro">
      <div class="form-kicker">Send a message</div>
      <h2 class="form-title">Tell us what you need</h2>
      <p class="form-copy">
        This opens your email app with everything filled in for
        <strong>{{ company.contacts.email }}</strong>.
      </p>
    </div>

    <div class="topic-row" role="group" aria-label="Topic">
      <button
        v-for="item in topics"
        :key="item"
        type="button"
        class="topic-chip"
        :class="{ 'is-active': topic === item }"
        @click="topic = item"
      >
        {{ item }}
      </button>
    </div>

    <div class="field-grid">
      <label class="field">
        <span>Full name</span>
        <input v-model="name" type="text" required placeholder="Your name" autocomplete="name" />
      </label>
      <label class="field">
        <span>Email</span>
        <input v-model="email" type="email" required placeholder="you@company.com" autocomplete="email" />
      </label>
      <label class="field field--full">
        <span>Phone <em>(optional)</em></span>
        <input v-model="phone" type="tel" placeholder="+27 …" autocomplete="tel" />
      </label>
      <label class="field field--full">
        <span>Message</span>
        <textarea v-model="message" rows="5" required placeholder="Share a short note about your project or question." />
      </label>
    </div>

    <button type="submit" class="submit-btn">
      Open email to send
      <v-icon icon="mdi-arrow-top-right" size="18" />
    </button>
  </form>
</template>

<style scoped>
.contact-form {
  display: flex;
  flex-direction: column;
  gap: 1.35rem;
}

.form-kicker {
  font-size: 0.72rem;
  font-weight: 700;
  letter-spacing: 0.14em;
  text-transform: uppercase;
  color: #0f766e;
  margin-bottom: 0.45rem;
}

.form-title {
  margin: 0 0 0.45rem;
  font-family: var(--font-display);
  font-size: clamp(1.45rem, 3.5vw, 1.9rem);
  font-weight: 700;
  letter-spacing: -0.03em;
  color: #0b1f2a;
}

.form-copy {
  margin: 0;
  color: rgba(11, 31, 42, 0.68);
  line-height: 1.55;
}

.topic-row {
  display: flex;
  flex-wrap: wrap;
  gap: 0.5rem;
}

.topic-chip {
  appearance: none;
  border: 1px solid rgba(13, 148, 136, 0.16);
  background: rgba(255, 255, 255, 0.75);
  color: rgba(11, 31, 42, 0.72);
  border-radius: 999px;
  padding: 0.5rem 0.9rem;
  font: inherit;
  font-size: 0.84rem;
  font-weight: 650;
  cursor: pointer;
  transition:
    background 0.2s ease,
    color 0.2s ease,
    border-color 0.2s ease;
}

.topic-chip.is-active,
.topic-chip:hover {
  color: #fff;
  border-color: transparent;
  background: linear-gradient(135deg, #0d9488, #0369a1);
}

.field-grid {
  display: grid;
  gap: 0.9rem;
}

@media (min-width: 700px) {
  .field-grid {
    grid-template-columns: 1fr 1fr;
  }

  .field--full {
    grid-column: 1 / -1;
  }
}

.field {
  display: flex;
  flex-direction: column;
  gap: 0.4rem;
}

.field span {
  font-size: 0.82rem;
  font-weight: 700;
  color: rgba(11, 31, 42, 0.7);
}

.field em {
  font-style: normal;
  font-weight: 500;
  opacity: 0.65;
}

.field input,
.field textarea {
  width: 100%;
  border: 1px solid rgba(13, 148, 136, 0.16);
  background: rgba(255, 255, 255, 0.88);
  border-radius: 14px;
  padding: 0.85rem 0.95rem;
  font: inherit;
  color: #0b1f2a;
  outline: none;
  transition:
    border-color 0.2s ease,
    box-shadow 0.2s ease;
}

.field textarea {
  resize: vertical;
  min-height: 140px;
}

.field input:focus,
.field textarea:focus {
  border-color: rgba(13, 148, 136, 0.45);
  box-shadow: 0 0 0 4px rgba(13, 148, 136, 0.12);
}

.submit-btn {
  appearance: none;
  border: 0;
  align-self: stretch;
  display: inline-flex;
  align-items: center;
  justify-content: center;
  gap: 0.45rem;
  min-height: 52px;
  padding: 0 1.25rem;
  border-radius: 16px;
  font: inherit;
  font-weight: 700;
  color: #fff;
  cursor: pointer;
  background: linear-gradient(135deg, #0d9488, #0369a1);
  box-shadow: 0 14px 28px rgba(13, 148, 136, 0.28);
  transition:
    transform 0.2s ease,
    box-shadow 0.2s ease;
}

.submit-btn:hover {
  transform: translateY(-1px);
  box-shadow: 0 18px 34px rgba(13, 148, 136, 0.34);
}

@media (min-width: 700px) {
  .submit-btn {
    align-self: start;
    min-width: 240px;
  }
}

@media (prefers-reduced-motion: reduce) {
  .submit-btn {
    transition: none;
  }
}
</style>
