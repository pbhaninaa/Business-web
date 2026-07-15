export interface NavItem {
  label: string
  to: string
  exact?: boolean
  cta?: boolean
  highlight?: boolean
}

/** Static site pages. Division mega-menu is injected from enabled divisions. */
export const primaryNav: NavItem[] = [
  { label: 'Home', to: '/', exact: true },
  { label: 'About', to: '/about' },
  { label: 'Services', to: '/services' },
  { label: 'Projects', to: '/projects' },
  { label: 'Gallery', to: '/gallery' },
  { label: 'Careers', to: '/careers' },
  { label: 'News', to: '/news' },
  { label: 'Contact', to: '/contact' },
]

export const actionNav: NavItem[] = [
  { label: 'Request Quote', to: '/quote', cta: true },
  { label: 'Client Portal', to: '/portal', highlight: true },
]
