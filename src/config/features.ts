export type DivisionKey = 'security' | 'systems' | 'stay' | 'defence'

/**
 * Single source of truth for which divisions appear site-wide.
 * Set a key to `false` to remove it from nav, home, footer, search, sitemap, etc.
 *
 * Currently only SPHILA Systems is live.
 */
export const divisionFeatures: Record<DivisionKey, boolean> = {
  security: false,
  systems: true,
  stay: false,
  defence: false,
}
