import type { DivisionKey } from './features'

export interface HostedPlatform {
  id: string
  name: string
  shortName: string
  description: string
  url: string
  icon: string
  divisionKey: DivisionKey
  category: string
}

/**
 * Live SPHILA Systems platforms.
 * Shown on Home + Systems division pages when Systems is enabled.
 */
export const hostedPlatforms: HostedPlatform[] = [
  {
    id: 'marketplace',
    name: 'SPHILA MarketPlace',
    shortName: 'MarketPlace',
    description:
      'Agricultural marketplace connecting providers and clients for product sales and equipment rentals — with inventory control, orders and provider dashboards.',
    url: 'https://marketplace.sphilagroup.com/',
    icon: 'mdi-storefront-outline',
    divisionKey: 'systems',
    category: 'Commerce',
  },
  {
    id: 'servicehub',
    name: 'SPHILA ServiceHub',
    shortName: 'ServiceHub',
    description:
      'Services marketplace connecting clients with local providers — bookings, payments, tracking and provider operations across trades and service categories.',
    url: 'https://www.servicehub.sphilagroup.com/',
    icon: 'mdi-handshake-outline',
    divisionKey: 'systems',
    category: 'Operations',
  },
  {
    id: 'lendhand',
    name: 'SPHILA LendHand',
    shortName: 'LendHand',
    description:
      'Multi-tenant micro-lending platform for merchants and borrowers — KYC, loan applications, approvals, repayments and audit-ready workflows.',
    url: 'https://lendhand.sphilagroup.com/',
    icon: 'mdi-hand-coin-outline',
    divisionKey: 'systems',
    category: 'Finance',
  },
  {
    id: 'productstore',
    name: 'SPHILA ProductStore',
    shortName: 'ProductStore',
    description:
      'Multi-tenant storefront for merchants — product catalogues, checkout, salon bookings, EFT and cash payments, and a merchant admin console.',
    url: 'https://productstore.sphilagroup.com/',
    icon: 'mdi-shopping-outline',
    divisionKey: 'systems',
    category: 'Commerce',
  },
]
