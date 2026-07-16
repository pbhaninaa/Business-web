import type { DivisionKey } from './features'

export interface DivisionService {
  id: string
  name: string
  description: string
  icon: string
}

export interface DivisionDefinition {
  key: DivisionKey
  name: string
  shortName: string
  slug: string
  icon: string
  accent: string
  description: string
  overview: string
  heroImage: string
  featuredImage: string
  industries: string[]
  services: DivisionService[]
  faqs: { question: string; answer: string }[]
}

export const divisions: Record<DivisionKey, DivisionDefinition> = {
  security: {
    key: 'security',
    name: 'SPHILA Security',
    shortName: 'Security',
    slug: 'security',
    icon: 'mdi-shield-check',
    accent: '#0d9488',
    description:
      'Professional guarding, corporate protection, CCTV monitoring and access control designed for measurable outcomes.',
    overview:
      'SPHILA Security delivers disciplined security operations across commercial, retail, residential and event environments. Clear SOPs, trained personnel and operational visibility keep people, property and continuity protected.',
    heroImage:
      'https://images.unsplash.com/photo-1557597774-9d273605dfa9?auto=format&fit=crop&w=1600&q=80',
    featuredImage:
      'https://images.unsplash.com/photo-1582139329536-e7284fece509?auto=format&fit=crop&w=1200&q=80',
    industries: ['Corporate', 'Construction', 'Retail', 'Residential', 'Events'],
    services: [
      { id: 'guards', name: 'Security Guards', description: 'Trained officers for access control, patrols and asset protection.', icon: 'mdi-account-tie-hat' },
      { id: 'corporate', name: 'Corporate Security', description: 'Office and campus security programmes with reporting.', icon: 'mdi-office-building' },
      { id: 'construction', name: 'Construction Security', description: 'Site protection, material control and after-hours coverage.', icon: 'mdi-hard-hat' },
      { id: 'retail', name: 'Retail Security', description: 'Loss prevention and customer-safe store presence.', icon: 'mdi-storefront' },
      { id: 'residential', name: 'Residential Security', description: 'Estate and complex guarding with visitor control.', icon: 'mdi-home-lock' },
      { id: 'vip', name: 'VIP Protection', description: 'Close protection for executives and high-profile guests.', icon: 'mdi-account-star' },
      { id: 'events', name: 'Event Security', description: 'Crowd management, entry control and risk planning.', icon: 'mdi-ticket-confirmation' },
      { id: 'access', name: 'Access Control', description: 'People, vehicle and credential workflows for secure sites.', icon: 'mdi-door-closed-lock' },
      { id: 'cctv', name: 'CCTV Monitoring', description: 'Camera oversight with response-ready procedures.', icon: 'mdi-cctv' },
      { id: 'patrol', name: 'Patrol Services', description: 'Scheduled and random patrols with incident logging.', icon: 'mdi-walk' },
    ],
    faqs: [
      { question: 'Do you provide 24/7 coverage?', answer: 'Yes. We design shift patterns and supervisory models for continuous site coverage where required.' },
      { question: 'Can you cover multiple sites?', answer: 'Yes. Multi-site clients receive standardised SOPs, reporting and a dedicated operations contact.' },
    ],
  },
  systems: {
    key: 'systems',
    name: 'SPHILA Systems',
    shortName: 'Systems',
    slug: 'systems',
    icon: 'mdi-chip',
    accent: '#0369a1',
    description:
      'Software, SaaS, cloud, automation and cybersecurity solutions — including live platforms MarketPlace, ServiceHub, LendHand and ProductStore.',
    overview:
      'SPHILA Systems builds and operates digital platforms for African businesses. Our live suite includes MarketPlace (agriculture commerce), ServiceHub (local services marketplace), LendHand (micro-lending) and ProductStore (multi-tenant storefronts), alongside custom software, cloud, automation and cybersecurity consulting.',
    heroImage:
      'https://images.unsplash.com/photo-1555066931-4365d14bab8c?auto=format&fit=crop&w=1600&q=80',
    featuredImage:
      'https://images.unsplash.com/photo-1542831371-29b0f74f9713?auto=format&fit=crop&w=1200&q=80',
    industries: ['Enterprise', 'Retail', 'Logistics', 'Finance', 'Public Sector'],
    services: [
      { id: 'software', name: 'Software Development', description: 'Custom systems designed for reliability and scale.', icon: 'mdi-code-tags' },
      { id: 'saas', name: 'SaaS Products', description: 'Subscription platforms with governance and reporting.', icon: 'mdi-cloud' },
      { id: 'mobile', name: 'Mobile Applications', description: 'Native-feel apps for customers and field teams.', icon: 'mdi-cellphone' },
      { id: 'web', name: 'Web Applications', description: 'High-performance websites and business portals.', icon: 'mdi-web' },
      { id: 'cloud', name: 'Cloud Solutions', description: 'Cloud architecture, migration and optimisation.', icon: 'mdi-server' },
      { id: 'ai', name: 'Artificial Intelligence', description: 'Practical AI features that reduce friction.', icon: 'mdi-robot' },
      { id: 'automation', name: 'Business Automation', description: 'Workflow automation across teams and systems.', icon: 'mdi-cog-sync' },
      { id: 'api', name: 'API Development', description: 'Secure integrations and service layers.', icon: 'mdi-api' },
      { id: 'erp', name: 'ERP Systems', description: 'Implementations and custom ERP extensions.', icon: 'mdi-desktop-classic' },
      { id: 'consulting', name: 'IT Consulting', description: 'Architecture and digital transformation advisory.', icon: 'mdi-account-tie' },
      { id: 'cyber', name: 'Cybersecurity', description: 'Controls, assessments and secure delivery practices.', icon: 'mdi-shield-lock' },
    ],
    faqs: [
      { question: 'Which platforms are live now?', answer: 'MarketPlace, ServiceHub, LendHand and ProductStore are live at marketplace.sphilagroup.com, servicehub.sphilagroup.com, lendhand.sphilagroup.com and productstore.sphilagroup.com.' },
      { question: 'Do you build bespoke systems?', answer: 'Yes. We deliver tailored platforms alongside our SaaS products from the SPHILA ecosystem.' },
      { question: 'Can you integrate existing software?', answer: 'Yes. API-first delivery is a core part of our approach.' },
    ],
  },
  stay: {
    key: 'stay',
    name: 'SPHILA Stay',
    shortName: 'Stay',
    slug: 'stay',
    icon: 'mdi-home-city',
    accent: '#0891b2',
    description:
      'Hospitality experiences spanning guest houses, lodges, adventure stays and conference venues.',
    overview:
      'SPHILA Stay focuses on dependable hospitality — from bed & breakfast and holiday homes to lodges, camping, hiking accommodation and conference packages.',
    heroImage:
      'https://images.unsplash.com/photo-1566073771259-6a8506099945?auto=format&fit=crop&w=1600&q=80',
    featuredImage:
      'https://images.unsplash.com/photo-1582719478250-c89cae4dc85b?auto=format&fit=crop&w=1200&q=80',
    industries: ['Tourism', 'Corporate Travel', 'Events', 'Adventure'],
    services: [
      { id: 'bnb', name: 'Bed & Breakfast', description: 'Comfortable short stays with attentive service.', icon: 'mdi-bed' },
      { id: 'guest', name: 'Guest Houses', description: 'Private guest house options for families and teams.', icon: 'mdi-home-group' },
      { id: 'holiday', name: 'Holiday Homes', description: 'Self-catering and weekend getaway homes.', icon: 'mdi-home-heart' },
      { id: 'lodges', name: 'Lodges', description: 'Lodge stays designed for rest and scenery.', icon: 'mdi-terrain' },
      { id: 'camping', name: 'Camping', description: 'Camping facilities for outdoor stays.', icon: 'mdi-tent' },
      { id: 'hiking', name: 'Hiking Accommodation', description: 'Base stays for trail and nature trips.', icon: 'mdi-hiking' },
      { id: 'adventure', name: 'Adventure Packages', description: 'Curated outdoor experiences with lodging.', icon: 'mdi-map-marker-path' },
      { id: 'conference', name: 'Conference Venues', description: 'Meeting spaces with catering support.', icon: 'mdi-presentation' },
      { id: 'tours', name: 'Tour Packages', description: 'Local tour packages for leisure guests.', icon: 'mdi-bus' },
    ],
    faqs: [
      { question: 'How do I book?', answer: 'Request a quote online or contact our hospitality desk for availability.' },
      { question: 'Do you host conferences?', answer: 'Yes. Conference venues and packages are available on selected properties.' },
    ],
  },
  defence: {
    key: 'defence',
    name: 'SPHILA Defence',
    shortName: 'Defence',
    slug: 'defence',
    icon: 'mdi-target',
    accent: '#0f766e',
    description:
      'Self-defence, firearm proficiency, tactical training and corporate safety programmes.',
    overview:
      'SPHILA Defence delivers structured, safety-first training — from self-defence classes and shooting range sessions to tactical training and corporate emergency response programmes.',
    heroImage:
      'https://images.unsplash.com/photo-1555597673-b21d5c935865?auto=format&fit=crop&w=1600&q=80',
    featuredImage:
      'https://images.unsplash.com/photo-1571019614242-c5c5dee9f50b?auto=format&fit=crop&w=1200&q=80',
    industries: ['Individuals', 'Security Officers', 'Corporate Teams', 'Law Enforcement Prep'],
    services: [
      { id: 'self-defence', name: 'Self Defence Classes', description: 'Practical techniques for personal safety.', icon: 'mdi-hand-back-left' },
      { id: 'firearm', name: 'Firearm Training', description: 'Safety-first firearm competency training.', icon: 'mdi-target-account' },
      { id: 'range', name: 'Shooting Range', description: 'Range sessions focused on discipline and confidence.', icon: 'mdi-bullseye-arrow' },
      { id: 'tactical', name: 'Tactical Training', description: 'Progressive tactical drills for professionals.', icon: 'mdi-shield-account' },
      { id: 'officer', name: 'Security Officer Training', description: 'Training programmes aligned to operational readiness.', icon: 'mdi-account-badge' },
      { id: 'corporate-safety', name: 'Corporate Safety Training', description: 'Workplace safety and awareness programmes.', icon: 'mdi-domain' },
      { id: 'emergency', name: 'Emergency Response Training', description: 'Preparedness drills for crisis scenarios.', icon: 'mdi-alarm-light' },
    ],
    faqs: [
      { question: 'Who can attend?', answer: 'We train individuals, corporate teams and security professionals. Some courses have eligibility requirements.' },
      { question: 'Is training safety-first?', answer: 'Yes. Safety protocols and progressive competency are non-negotiable.' },
    ],
  },
}
