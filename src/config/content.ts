import type { DivisionKey } from './features'

export interface StatItem {
  id: string
  label: string
  value: number
  suffix?: string
}

export interface ProjectItem {
  id: string
  title: string
  summary: string
  divisionKey: DivisionKey
  image: string
  industry: string
}

export interface TestimonialItem {
  id: string
  quote: string
  author: string
  role: string
  divisionKey?: DivisionKey
}

export interface PartnerItem {
  id: string
  name: string
}

export interface NewsItem {
  id: string
  title: string
  summary: string
  category: 'Security' | 'Technology' | 'Hospitality' | 'Training' | 'Corporate'
  divisionKey?: DivisionKey
  date: string
  image: string
}

export interface VacancyItem {
  id: string
  title: string
  location: string
  type: string
  divisionKey: DivisionKey
  summary: string
}

export interface GalleryItem {
  id: string
  title: string
  type: 'image' | 'video' | 'before-after' | 'event' | 'project'
  divisionKey: DivisionKey
  image: string
}

export const hero = {
  eyebrow: 'Group · Systems · Live products',
  title: 'Platforms that move real work forward',
  subtitle:
    'MarketPlace, ServiceHub, LendHand and ProductStore are live now. SPHILA Systems builds software African businesses actually run on.',
  primaryCta: { label: 'View live platforms', to: '/platforms' },
  secondaryCta: { label: 'Contact us', to: '/contact' },
  image:
    'https://images.unsplash.com/photo-1461749280684-dccba630e2f6?auto=format&fit=crop&w=1800&q=80',
}

export const stats: StatItem[] = [
  { id: 'platforms', label: 'Live platforms', value: 4 },
  { id: 'ops', label: 'Active division', value: 1 },
  { id: 'projects', label: 'Products in production', value: 4 },
  { id: 'uptime', label: 'Service reliability focus', value: 99, suffix: '%' },
]

export const whyChooseUs = [
  {
    title: 'Governance that scales',
    description: 'Clear accountability, reporting and multi-site execution standards.',
    icon: 'mdi-scale-balance',
  },
  {
    title: 'Operational excellence',
    description: 'Disciplined delivery across security, systems and training programmes.',
    icon: 'mdi-radar',
  },
  {
    title: 'Technology advantage',
    description: 'Modern platforms that improve visibility, speed and control.',
    icon: 'mdi-lightning-bolt',
  },
  {
    title: 'Community impact',
    description: 'We build businesses that create jobs and strengthen service outcomes.',
    icon: 'mdi-account-group',
  },
]

export const industries = [
  'Corporate',
  'Retail',
  'Construction',
  'Hospitality',
  'Logistics',
  'Education',
  'Finance',
  'Events',
]

export const projects: ProjectItem[] = [
  {
    id: 'p1',
    title: 'Multi-site corporate guarding programme',
    summary: 'Standardised SOPs, CCTV oversight and shift reporting across regional offices.',
    divisionKey: 'security',
    industry: 'Corporate',
    image: 'https://images.unsplash.com/photo-1497366216548-37526070297c?auto=format&fit=crop&w=1000&q=80',
  },
  {
    id: 'p2',
    title: 'Operations SaaS rollout',
    summary: 'Web and mobile workflows for bookings, reporting and team coordination.',
    divisionKey: 'systems',
    industry: 'Enterprise',
    image: 'https://images.unsplash.com/photo-1551288049-bebda4e38f71?auto=format&fit=crop&w=1000&q=80',
  },
  {
    id: 'p3',
    title: 'Corporate safety training series',
    summary: 'Emergency response and workplace awareness programmes for multi-branch teams.',
    divisionKey: 'defence',
    industry: 'Corporate Teams',
    image: 'https://images.unsplash.com/photo-1517836357463-d25dfeac3438?auto=format&fit=crop&w=1000&q=80',
  },
  {
    id: 'p4',
    title: 'Lodge and conference guest experience',
    summary: 'Hospitality package design with reliable reservations support.',
    divisionKey: 'stay',
    industry: 'Tourism',
    image: 'https://images.unsplash.com/photo-1571896349842-33c89424de2d?auto=format&fit=crop&w=1000&q=80',
  },
]

export const testimonials: TestimonialItem[] = [
  {
    id: 't1',
    quote: 'Visible reporting and consistent site presence made a measurable difference to our risk posture.',
    author: 'Operations Director',
    role: 'Multi-site commercial client',
    divisionKey: 'security',
  },
  {
    id: 't2',
    quote: 'The platform rollout was clean, secure and built for scale — leadership finally has usable visibility.',
    author: 'IT Manager',
    role: 'Retail group',
    divisionKey: 'systems',
  },
  {
    id: 't3',
    quote: 'Training was disciplined and practical. Our teams left more confident and better prepared.',
    author: 'HR Lead',
    role: 'Enterprise services',
    divisionKey: 'defence',
  },
]

export const partners: PartnerItem[] = [
  { id: 'pa1', name: 'Northbridge Group' },
  { id: 'pa2', name: 'Atlas Retail' },
  { id: 'pa3', name: 'Summit Logistics' },
  { id: 'pa4', name: 'Harbour Events' },
  { id: 'pa5', name: 'Ridge Estates' },
  { id: 'pa6', name: 'Keystone Finance' },
]

export const news: NewsItem[] = [
  {
    id: 'n1',
    title: 'Strengthening multi-site security reporting',
    summary: 'How standardised incident logs and shift visibility improve accountability.',
    category: 'Security',
    divisionKey: 'security',
    date: '2026-06-12',
    image: 'https://images.unsplash.com/photo-1454165804606-c3d57bc86b40?auto=format&fit=crop&w=900&q=80',
  },
  {
    id: 'n2',
    title: 'Modernising operations with SaaS platforms',
    summary: 'Practical digital systems that reduce friction without disrupting day-to-day work.',
    category: 'Technology',
    divisionKey: 'systems',
    date: '2026-05-28',
    image: 'https://images.unsplash.com/photo-1519389956473-69d0397d4f82?auto=format&fit=crop&w=900&q=80',
  },
  {
    id: 'n3',
    title: 'Safety-first defence training for teams',
    summary: 'Structured programmes for personal safety and emergency response readiness.',
    category: 'Training',
    divisionKey: 'defence',
    date: '2026-05-04',
    image: 'https://images.unsplash.com/photo-1534438327276-14e5300c3a48?auto=format&fit=crop&w=900&q=80',
  },
  {
    id: 'n4',
    title: 'SPHILA Group: growing with purpose',
    summary: 'Our commitment to durable businesses and community impact.',
    category: 'Corporate',
    date: '2026-04-18',
    image: 'https://images.unsplash.com/photo-1521737604893-d14cc237f11d?auto=format&fit=crop&w=900&q=80',
  },
]

export const vacancies: VacancyItem[] = [
  {
    id: 'v1',
    title: 'Site Security Supervisor',
    location: 'Johannesburg',
    type: 'Full-time',
    divisionKey: 'security',
    summary: 'Lead shift teams, enforce SOPs and maintain incident reporting standards.',
  },
  {
    id: 'v2',
    title: 'Full-Stack Developer',
    location: 'Hybrid / Remote',
    type: 'Full-time',
    divisionKey: 'systems',
    summary: 'Build and improve SaaS platforms with a focus on reliability and UX.',
  },
  {
    id: 'v3',
    title: 'Firearms Training Instructor',
    location: 'Gauteng',
    type: 'Contract',
    divisionKey: 'defence',
    summary: 'Deliver safety-first firearm and tactical training programmes.',
  },
]

export const gallery: GalleryItem[] = [
  {
    id: 'g1',
    title: 'Corporate site coverage',
    type: 'project',
    divisionKey: 'security',
    image: 'https://images.unsplash.com/photo-1497366811353-6870744d04b2?auto=format&fit=crop&w=900&q=80',
  },
  {
    id: 'g2',
    title: 'Platform dashboard',
    type: 'image',
    divisionKey: 'systems',
    image: 'https://images.unsplash.com/photo-1555949963-aa79dcee981c?auto=format&fit=crop&w=900&q=80',
  },
  {
    id: 'g3',
    title: 'Training facility',
    type: 'event',
    divisionKey: 'defence',
    image: 'https://images.unsplash.com/photo-1519315901367-f34ff9154487?auto=format&fit=crop&w=900&q=80',
  },
  {
    id: 'g4',
    title: 'Hospitality stay',
    type: 'image',
    divisionKey: 'stay',
    image: 'https://images.unsplash.com/photo-1611892440504-42a792e24d32?auto=format&fit=crop&w=900&q=80',
  },
  {
    id: 'g5',
    title: 'Before & after access control',
    type: 'before-after',
    divisionKey: 'security',
    image: 'https://images.unsplash.com/photo-1563986768609-322da13575f3?auto=format&fit=crop&w=900&q=80',
  },
  {
    id: 'g6',
    title: 'Community event support',
    type: 'event',
    divisionKey: 'security',
    image: 'https://images.unsplash.com/photo-1540575467063-178a50c2df87?auto=format&fit=crop&w=900&q=80',
  },
]

export const departments = [
  { name: 'General Enquiries', email: 'info@sphila.co.za', phone: '+27 11 000 0000' },
  { name: 'Sales & Quotes', email: 'sales@sphila.co.za', phone: '+27 11 000 0001' },
  { name: 'Careers', email: 'careers@sphila.co.za', phone: '+27 11 000 0002' },
  { name: 'Emergency Security Desk', email: 'emergency@sphila.co.za', phone: '+27 82 000 0000' },
]
