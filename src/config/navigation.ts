export interface NavItem {
  label: string
  to: string
  exact?: boolean
  cta?: boolean
  highlight?: boolean
  external?: boolean
}

/**
 * Lean nav — brand acts as Home. Contact is the action CTA only.
 */
export const primaryNav: NavItem[] = [
  { label: 'About', to: '/about' },
  { label: 'Divisions', to: '/divisions' },
  { label: 'Platforms', to: '/platforms' },
]

export const actionNav: NavItem[] = [
  { label: 'Contact us', to: '/contact', cta: true },
]

export const footerNav: NavItem[] = [
  { label: 'About', to: '/about' },
  { label: 'Divisions', to: '/divisions' },
  { label: 'Live platforms', to: '/platforms' },
  { label: 'Contact', to: '/contact' },
]
