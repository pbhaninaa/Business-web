export const company = {
  legalName: 'SPHILA Group (Pty) Ltd',
  shortName: 'SPHILA',
  tagline: 'Building Safer Operations. Smarter Systems. Stronger Growth.',
  description:
    'SPHILA Group is a diversified South African holding company delivering trusted security services, technology platforms, hospitality experiences, and professional defence training.',
  logoText: 'SPHILA',
  foundedYear: 2018,
  registration: 'Registration details available on request',
  address: {
    line1: 'Johannesburg, Gauteng',
    line2: 'South Africa',
    country: 'South Africa',
  },
  contacts: {
    phone: '+27 11 000 0000',
    emergency: '+27 82 000 0000',
    email: 'info@sphila.co.za',
    sales: 'sales@sphila.co.za',
    careers: 'careers@sphila.co.za',
    whatsapp: '+27820000000',
  },
  hours: {
    weekdays: 'Monday – Friday: 08:00 – 17:00',
    saturday: 'Saturday: 09:00 – 13:00',
    sunday: 'Sunday: Closed',
    emergencyNote: 'Emergency security response available 24/7',
  },
  maps: {
    embedUrl:
      'https://www.google.com/maps/embed?pb=!1m18!1m12!1m3!1d3580.0!2d28.0473!3d-26.2041!2m3!1f0!2f0!3f0!3m2!1i1024!2i768!4f13.1!3m3!1m2!1s0x0%3A0x0!2zMjYsMjA0MVcuTiAyOCw0NyczRS4!5e0!3m2!1sen!2sza!4v1',
    directionsUrl: 'https://maps.google.com/?q=Johannesburg+South+Africa',
  },
  social: {
    linkedin: 'https://www.linkedin.com/',
    facebook: 'https://www.facebook.com/',
    x: 'https://x.com/',
    youtube: 'https://www.youtube.com/',
  },
  portalUrl: '/portal',
  colors: {
    primary: '#0d9488',
    secondary: '#0369a1',
    accent: '#0891b2',
  },
} as const

export type CompanyConfig = typeof company
