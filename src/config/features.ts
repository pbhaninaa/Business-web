export type DivisionKey =
  | 'security'
  | 'systems'
  | 'stay'
  | 'defence'
  | 'adventures'
  | 'range'
  | 'events'
  | 'transport'
  | 'facilities'
  | 'academy'
  | 'agri'
  | 'energy'
  | 'logistics'
  | 'construction'
  | 'media'

/**
 * DIVISION ON/OFF SWITCHES — the only file you need to edit to show or hide a division.
 *
 *   true  = live: shown on Home, /divisions, the quote form, and its own page works
 *   false = hidden everywhere; its URL (e.g. /divisions/media) redirects to Home
 *
 * Content for each division lives in `divisions.ts`; switching one off keeps that
 * content, so you can turn it back on at any time.
 */
export const divisionFeatures: Record<DivisionKey, boolean> = {
  systems: true, //      SPHILA Systems      — software & live platforms
  security: true, //     SPHILA Security     — guarding & security operations
  stay: true, //         SPHILA Stay         — guest houses, lodges, venues
  defence: true, //      SPHILA Defence      — self-defence & tactical training
  adventures: true, //   SPHILA Adventures   — hiking, quad biking, paintball
  range: true, //        SPHILA Range        — shooting range
  events: true, //       SPHILA Events       — event planning & staging
  transport: true, //    SPHILA Transport    — shuttles & transfers
  facilities: true, //   SPHILA Facilities   — cleaning, gardening, maintenance
  academy: true, //      SPHILA Academy      — courses & skills training
  agri: true, //         SPHILA Agri         — farming & produce
  energy: true, //       SPHILA Energy       — solar & backup power
  logistics: true, //    SPHILA Logistics    — courier & warehousing
  construction: true, // SPHILA Construction — building & renovations
  media: true, //        SPHILA Media        — photo, video, branding
}
