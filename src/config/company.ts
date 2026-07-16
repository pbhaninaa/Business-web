import logoUrl from '@/assets/logo.png'
import logoCircleUrl from '@/assets/logo-circle.png'

export const company = {
  legalName: 'SPHILA Group (Pty) Ltd',
  shortName: 'SPHILA',
  tagline: 'Software platforms that run real operations.',
  description:
    'SPHILA Group builds and hosts digital platforms for African businesses. SPHILA Systems is live today with MarketPlace, ServiceHub, LendHand and ProductStore.',
  logoText: 'SPHILA',
  logo: logoUrl,
  logoCircle: logoCircleUrl,
  foundedYear: 2018,
  address: {
    line1: 'Johannesburg, Gauteng',
    line2: 'South Africa',
    country: 'South Africa',
  },
  contacts: {
    email: 'sphilagroup@gmail.com',
    sales: 'sphilagroup@gmail.com',
  },
  hours: {
    weekdays: 'Monday – Friday: 08:00 – 17:00 SAST',
  },
  colors: {
    primary: '#0d9488',
    secondary: '#0369a1',
    accent: '#0891b2',
  },
} as const

export type CompanyConfig = typeof company
