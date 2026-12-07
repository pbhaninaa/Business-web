import type { DivisionKey } from './features'

export interface HostedPlatform {
  id: string
  name: string
  shortName: string
  description: string
  benefits: string[]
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
      'An agricultural marketplace for growers, equipment owners and buyers. List produce and machinery, take orders, control stock and run the shop from a provider dashboard — built for South African farms and agri traders.',
    benefits: [
      'Reach buyers without a stall or middleman',
      'Sell produce and rent equipment from one catalogue',
      'Track inventory, orders and payouts in one dashboard',
      'Paystack checkout with email, SMS and WhatsApp alerts',
    ],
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
      'A local services marketplace that matches clients with trades and providers. Book the job, pay securely, follow progress, and let providers run their diary, jobs and support from one operations console.',
    benefits: [
      'Find and book a local provider in minutes',
      'Track the job from booking through to completion',
      'Providers manage work, tickets and payouts in one place',
      'Paystack payments with SMS, email and WhatsApp updates',
    ],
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
      'A multi-tenant micro-lending platform for merchants who issue small loans and borrowers who apply for them. KYC, applications, approvals, repayments and an audit trail sit in one governed workflow.',
    benefits: [
      'Shorter path from application to disbursement',
      'Each merchant runs their own loan book',
      'KYC, approvals and repayments stay audit-ready',
      'Borrowers get SMS and email updates; repay with Paystack',
    ],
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
      'A multi-tenant storefront for merchants who need a branded shop without building from scratch. Catalogues, checkout, salon bookings, EFT, cash and card, plus an admin console where unused features stay hidden.',
    benefits: [
      'Go live with a branded catalogue instead of a custom build',
      'Sell products and take salon bookings in one store',
      'Accept EFT, cash and Paystack without extra wiring',
      'Turn email, SMS and tickets on or off from admin',
    ],
    url: 'https://productstore.sphilagroup.com/',
    icon: 'mdi-shopping-outline',
    divisionKey: 'systems',
    category: 'Commerce',
  },
]
