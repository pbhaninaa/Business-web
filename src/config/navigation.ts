export interface NavItem {
  label: string
  to: string
  exact?: boolean
  cta?: boolean
  highlight?: boolean
  external?: boolean
}

/**
 * Lean nav — only pages that are live and useful right now.
 * Stub surfaces (portal, careers, news, gallery, projects) stay out of the UI.
 */
export const primaryNav: NavItem[] = [
  { label: 'Home', to: '/', exact: true },
  { label: 'About', to: '/about' },
  { label: 'Systems', to: '/divisions/systems' },
  { label: 'Platforms', to: '/#platforms' },
  { label: 'Contact', to: '/contact' },
]

export const actionNav: NavItem[] = [
  { label: 'Contact us', to: '/contact', cta: true },
]

export const footerNav: NavItem[] = [
  { label: 'About', to: '/about' },
  { label: 'Systems', to: '/divisions/systems' },
  { label: 'Live platforms', to: '/#platforms' },
  { label: 'Contact', to: '/contact' },
]
