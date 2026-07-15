# SPHILA Group (Pty) Ltd — Corporate Website

Premium, config-driven corporate website for **SPHILA Group**.

## Stack

- Vue 3 + Vite + TypeScript
- Vuetify 3 + Material Design Icons
- Vue Router + Pinia
- Motion One animations
- PWA (`vite-plugin-pwa`)
- Light / Dark theme (ServiceHub color system)

## Quick start

```bash
cd sphila-group
npm install
npm run dev
```

Build:

```bash
npm run build
npm run preview
```

## Config-first architecture

All division visibility is controlled from **one file**:

`src/config/features.ts`

```ts
export const divisionFeatures = {
  security: true,
  systems: true,
  stay: false,
  defence: true,
}
```

When a key is `false`, that division disappears from:

- Home
- Navigation / Mega menu
- Services
- Footer
- Search
- Gallery / Careers / Projects / Testimonials filters
- Division routes

Company branding, contacts, maps, social links: `src/config/company.ts`  
Division definitions & services: `src/config/divisions.ts`  
Sample content (news, projects, gallery, vacancies): `src/config/content.ts`

## Theme colors (ServiceHub)

- Light primary: `#0d9488`
- Light secondary: `#0369a1`
- Dark primary: `#90caf9`
- Surfaces: slate / charcoal

## Notes

- Forms are UI-complete with validation and success states — wire to email/API later.
- Client Portal is an entry stub ready for auth integration.
- Prefer adding new divisions only via `divisions.ts` + `features.ts`.
