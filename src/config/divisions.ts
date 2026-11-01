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
  adventures: {
    key: 'adventures',
    name: 'SPHILA Adventures',
    shortName: 'Adventures',
    slug: 'adventures',
    icon: 'mdi-hiking',
    accent: '#ea580c',
    description:
      'Outdoor activities and games — guided hikes, quad biking, paintball and team-building days.',
    overview:
      'SPHILA Adventures runs guided outdoor experiences for individuals, families, schools and corporate teams — from trail hikes and quad bike rides to paintball, obstacle courses and full team-building days, all with trained guides and safety briefings.',
    heroImage:
      'https://images.unsplash.com/photo-1551632811-561732d1e306?auto=format&fit=crop&w=1600&q=80',
    featuredImage:
      'https://images.unsplash.com/photo-1501555088652-021faa106b9b?auto=format&fit=crop&w=1200&q=80',
    industries: ['Individuals & Families', 'Schools', 'Corporate Teams', 'Tourism', 'Events'],
    services: [
      { id: 'hiking', name: 'Guided Hiking', description: 'Day and overnight trail hikes led by experienced guides.', icon: 'mdi-hiking' },
      { id: 'quad', name: 'Quad Biking', description: 'Guided quad bike trails for beginners and experienced riders.', icon: 'mdi-atv' },
      { id: 'paintball', name: 'Paintball', description: 'Paintball games with full protective gear and marshals.', icon: 'mdi-pistol' },
      { id: 'obstacle', name: 'Obstacle Courses', description: 'Outdoor challenge courses for all fitness levels.', icon: 'mdi-run-fast' },
      { id: 'team-building', name: 'Team Building', description: 'Structured outdoor games and challenges for corporate teams.', icon: 'mdi-account-group' },
      { id: 'mtb', name: 'Mountain Biking', description: 'Guided mountain bike routes with bike hire available.', icon: 'mdi-bike' },
      { id: 'parties', name: 'Parties & Events', description: 'Birthday, school and private adventure day packages.', icon: 'mdi-party-popper' },
    ],
    faqs: [
      { question: 'Do I need experience?', answer: 'No. Every activity starts with a safety briefing and guides adjust the pace to the group.' },
      { question: 'Is there an age limit?', answer: 'Age and height limits vary by activity. Quad biking and paintball have minimum ages; ask us when booking.' },
      { question: 'Can you host groups?', answer: 'Yes. We run packages for schools, birthday parties and corporate team-building days.' },
    ],
  },
  range: {
    key: 'range',
    name: 'SPHILA Range',
    shortName: 'Shooting Range',
    slug: 'range',
    icon: 'mdi-bullseye-arrow',
    accent: '#b91c1c',
    description:
      'A supervised shooting range for practice sessions, firearm hire, competitions and corporate shoot days.',
    overview:
      'SPHILA Range is a controlled, range-officer supervised facility for licensed shooters and first-timers alike. Book a lane, hire a firearm under supervision, join a league or bring your team for a corporate shoot day.',
    heroImage:
      'https://images.unsplash.com/photo-1595590424283-b8f17842773f?auto=format&fit=crop&w=1600&q=80',
    featuredImage:
      'https://images.unsplash.com/photo-1595590424283-b8f17842773f?auto=format&fit=crop&w=1200&q=80',
    industries: ['Licensed Owners', 'First-time Shooters', 'Security Companies', 'Corporate Teams', 'Sport Shooters'],
    services: [
      { id: 'lanes', name: 'Lane Bookings', description: 'Hourly lane bookings with a range officer on duty.', icon: 'mdi-target' },
      { id: 'hire', name: 'Firearm Hire', description: 'Supervised firearm hire for practice and try-before-you-buy sessions.', icon: 'mdi-pistol' },
      { id: 'intro', name: 'Intro to Shooting', description: 'First-timer sessions covering safety, handling and fundamentals.', icon: 'mdi-account-tie' },
      { id: 'competency', name: 'Competency Practice', description: 'Practice sessions ahead of competency and proficiency assessments.', icon: 'mdi-certificate' },
      { id: 'competitions', name: 'Leagues & Competitions', description: 'Regular club shoots, leagues and ranked competitions.', icon: 'mdi-trophy' },
      { id: 'corporate-shoot', name: 'Corporate Shoot Days', description: 'Private range bookings for teams and client events.', icon: 'mdi-account-group' },
      { id: 'shop', name: 'Range Shop', description: 'Ammunition, targets, hearing and eye protection.', icon: 'mdi-store' },
    ],
    faqs: [
      { question: 'Do I need a firearm licence?', answer: 'No licence is needed for supervised hire sessions. Bring your ID; licensed owners may use their own firearms.' },
      { question: 'Is a range officer present?', answer: 'Yes. Every session is supervised by a qualified range officer.' },
    ],
  },
  events: {
    key: 'events',
    name: 'SPHILA Events',
    shortName: 'Events',
    slug: 'events',
    icon: 'mdi-calendar-star',
    accent: '#c026d3',
    description:
      'End-to-end event planning — corporate functions, weddings, launches, sound, staging and décor.',
    overview:
      'SPHILA Events plans and runs events from first brief to final clean-up — venue sourcing, staging, sound and lighting, décor, catering coordination and on-the-day management, with SPHILA Security and Transport available as one package.',
    heroImage:
      'https://images.unsplash.com/photo-1492684223066-81342ee5ff30?auto=format&fit=crop&w=1600&q=80',
    featuredImage:
      'https://images.unsplash.com/photo-1492684223066-81342ee5ff30?auto=format&fit=crop&w=1200&q=80',
    industries: ['Corporate', 'Weddings & Private', 'Government', 'Brands & Launches', 'Festivals'],
    services: [
      { id: 'planning', name: 'Event Planning', description: 'Concept, budgeting, suppliers and run-of-show.', icon: 'mdi-calendar-star' },
      { id: 'corporate-events', name: 'Corporate Functions', description: 'Year-end functions, launches and conferences.', icon: 'mdi-domain' },
      { id: 'weddings', name: 'Weddings & Celebrations', description: 'Weddings, birthdays and private celebrations.', icon: 'mdi-party-popper' },
      { id: 'av', name: 'Sound, Lighting & Staging', description: 'PA systems, lighting rigs, stages and screens.', icon: 'mdi-microphone-variant' },
      { id: 'decor', name: 'Décor & Tents', description: 'Marquees, furniture hire and themed décor.', icon: 'mdi-tent' },
      { id: 'catering', name: 'Catering Coordination', description: 'Menus and vetted caterers for any headcount.', icon: 'mdi-food' },
    ],
    faqs: [
      { question: 'How far in advance should I book?', answer: 'Ideally 6–8 weeks for large events, but we can turn smaller events around faster.' },
      { question: 'Can you include security and transport?', answer: 'Yes. We can bundle SPHILA Security and SPHILA Transport into one quote.' },
    ],
  },
  transport: {
    key: 'transport',
    name: 'SPHILA Transport',
    shortName: 'Transport',
    slug: 'transport',
    icon: 'mdi-bus',
    accent: '#2563eb',
    description:
      'Shuttles, airport transfers, tour buses and contracted staff transport.',
    overview:
      'SPHILA Transport moves people safely and on time — airport transfers, event and conference shuttles, tour transport for SPHILA Stay and Adventures guests, and contracted daily staff transport for businesses.',
    heroImage:
      'https://images.unsplash.com/photo-1544620347-c4fd4a3d5957?auto=format&fit=crop&w=1600&q=80',
    featuredImage:
      'https://images.unsplash.com/photo-1544620347-c4fd4a3d5957?auto=format&fit=crop&w=1200&q=80',
    industries: ['Corporate', 'Tourism', 'Schools', 'Events', 'Government'],
    services: [
      { id: 'airport', name: 'Airport Transfers', description: 'Scheduled and on-demand airport pick-ups and drop-offs.', icon: 'mdi-airplane-takeoff' },
      { id: 'shuttles', name: 'Event Shuttles', description: 'Shuttle loops for conferences, weddings and festivals.', icon: 'mdi-van-passenger' },
      { id: 'staff', name: 'Staff Transport', description: 'Contracted daily transport for shift workers.', icon: 'mdi-bus' },
      { id: 'tours-transport', name: 'Tour Transport', description: 'Guided tour and day-trip transport.', icon: 'mdi-map-marker-distance' },
      { id: 'chauffeur', name: 'Chauffeur Service', description: 'Executive and VIP vehicles with driver.', icon: 'mdi-car-side' },
    ],
    faqs: [
      { question: 'Are drivers vetted?', answer: 'Yes. All drivers hold professional driving permits and are background-checked.' },
      { question: 'Do you offer monthly contracts?', answer: 'Yes. Staff transport is available on monthly and annual contracts.' },
    ],
  },
  facilities: {
    key: 'facilities',
    name: 'SPHILA Facilities',
    shortName: 'Facilities',
    slug: 'facilities',
    icon: 'mdi-broom',
    accent: '#16a34a',
    description:
      'Cleaning, gardening, maintenance and pest control for offices, estates and retail.',
    overview:
      'SPHILA Facilities keeps buildings clean, safe and working — contract cleaning, landscaping, planned maintenance and pest control, often bundled with SPHILA Security for a single facilities contract.',
    heroImage:
      'https://images.unsplash.com/photo-1581578731548-c64695cc6952?auto=format&fit=crop&w=1600&q=80',
    featuredImage:
      'https://images.unsplash.com/photo-1581578731548-c64695cc6952?auto=format&fit=crop&w=1200&q=80',
    industries: ['Offices', 'Residential Estates', 'Retail', 'Schools', 'Healthcare'],
    services: [
      { id: 'cleaning', name: 'Contract Cleaning', description: 'Daily, weekly and deep cleaning services.', icon: 'mdi-broom' },
      { id: 'garden', name: 'Gardening & Landscaping', description: 'Garden maintenance and landscape projects.', icon: 'mdi-flower' },
      { id: 'maintenance', name: 'Building Maintenance', description: 'Plumbing, electrical and general repairs.', icon: 'mdi-wrench' },
      { id: 'pest', name: 'Pest Control', description: 'Scheduled and emergency pest treatments.', icon: 'mdi-bug' },
      { id: 'hvac', name: 'HVAC Servicing', description: 'Air-conditioning installation and servicing.', icon: 'mdi-air-conditioner' },
    ],
    faqs: [
      { question: 'Can facilities and security be one contract?', answer: 'Yes. Bundling SPHILA Facilities with SPHILA Security is common for estates and offices.' },
    ],
  },
  academy: {
    key: 'academy',
    name: 'SPHILA Academy',
    shortName: 'Academy',
    slug: 'academy',
    icon: 'mdi-school',
    accent: '#7c3aed',
    description:
      'Short courses and skills training — security grades, first aid, IT, coding and guide training.',
    overview:
      'SPHILA Academy brings the training across the group into one place — security officer grades, first aid and safety, IT and coding bootcamps, and field-guide training — taught by practitioners from SPHILA divisions.',
    heroImage:
      'https://images.unsplash.com/photo-1524178232363-1fb2b075b655?auto=format&fit=crop&w=1600&q=80',
    featuredImage:
      'https://images.unsplash.com/photo-1524178232363-1fb2b075b655?auto=format&fit=crop&w=1200&q=80',
    industries: ['School Leavers', 'Job Seekers', 'Corporate Upskilling', 'Security Officers'],
    services: [
      { id: 'security-grades', name: 'Security Officer Grades', description: 'Training towards security officer grade certification.', icon: 'mdi-shield-check' },
      { id: 'first-aid', name: 'First Aid', description: 'First aid levels 1–3 and workplace safety.', icon: 'mdi-medical-bag' },
      { id: 'coding', name: 'IT & Coding Bootcamps', description: 'Practical software, cloud and support skills.', icon: 'mdi-laptop' },
      { id: 'guide', name: 'Field Guide Training', description: 'Hiking and outdoor guide training.', icon: 'mdi-hiking' },
      { id: 'business', name: 'Small Business Skills', description: 'Bookkeeping, marketing and digital selling.', icon: 'mdi-chart-line' },
    ],
    faqs: [
      { question: 'Are courses accredited?', answer: 'Selected courses are accredited; each course page states its certification.' },
    ],
  },
  agri: {
    key: 'agri',
    name: 'SPHILA Agri',
    shortName: 'Agri',
    slug: 'agri',
    icon: 'mdi-sprout',
    accent: '#65a30d',
    description:
      'Farming, fresh produce supply and agri-consulting, connected to the MarketPlace platform.',
    overview:
      'SPHILA Agri grows and supplies fresh produce, supports emerging farmers with advisory services, and links growers to buyers through the SPHILA MarketPlace platform.',
    heroImage:
      'https://images.unsplash.com/photo-1500937386664-56d1dfef3854?auto=format&fit=crop&w=1600&q=80',
    featuredImage:
      'https://images.unsplash.com/photo-1500937386664-56d1dfef3854?auto=format&fit=crop&w=1200&q=80',
    industries: ['Emerging Farmers', 'Retail & Wholesale', 'Restaurants', 'Co-operatives'],
    services: [
      { id: 'produce', name: 'Fresh Produce Supply', description: 'Vegetables and produce supplied to retailers and kitchens.', icon: 'mdi-sprout' },
      { id: 'livestock', name: 'Livestock', description: 'Livestock farming and supply.', icon: 'mdi-cow' },
      { id: 'advisory', name: 'Farmer Advisory', description: 'Planning, soil and crop advisory for emerging farmers.', icon: 'mdi-tractor' },
      { id: 'market-access', name: 'Market Access', description: 'Selling through SPHILA MarketPlace.', icon: 'mdi-cart' },
      { id: 'irrigation', name: 'Irrigation', description: 'Irrigation design and installation.', icon: 'mdi-water' },
    ],
    faqs: [
      { question: 'Can I sell my produce through SPHILA?', answer: 'Yes. Growers can list on SPHILA MarketPlace and access our buyer network.' },
    ],
  },
  energy: {
    key: 'energy',
    name: 'SPHILA Energy',
    shortName: 'Energy',
    slug: 'energy',
    icon: 'mdi-solar-power',
    accent: '#ca8a04',
    description:
      'Solar installations, inverters and backup power for homes and businesses.',
    overview:
      'SPHILA Energy keeps the lights on through load-shedding — solar PV, inverter and battery backup systems, sized, installed and maintained for homes, farms and businesses.',
    heroImage:
      'https://images.unsplash.com/photo-1509391366360-2e959784a276?auto=format&fit=crop&w=1600&q=80',
    featuredImage:
      'https://images.unsplash.com/photo-1509391366360-2e959784a276?auto=format&fit=crop&w=1200&q=80',
    industries: ['Homes', 'Small Business', 'Farms', 'Commercial Buildings'],
    services: [
      { id: 'solar', name: 'Solar PV Installation', description: 'Rooftop and ground-mount solar systems.', icon: 'mdi-solar-power' },
      { id: 'backup', name: 'Inverters & Batteries', description: 'Backup power systems for load-shedding.', icon: 'mdi-battery-charging' },
      { id: 'electrical', name: 'Electrical Installations', description: 'Compliant electrical work and certificates.', icon: 'mdi-lightning-bolt' },
      { id: 'efficiency', name: 'Energy Audits', description: 'Usage audits and efficiency recommendations.', icon: 'mdi-lightbulb-on' },
    ],
    faqs: [
      { question: 'How big a system do I need?', answer: 'We size systems from a site visit and your electricity bills, then quote options.' },
    ],
  },
  logistics: {
    key: 'logistics',
    name: 'SPHILA Logistics',
    shortName: 'Logistics',
    slug: 'logistics',
    icon: 'mdi-truck-delivery',
    accent: '#0369a1',
    description:
      'Courier, last-mile delivery and storage for online sellers and businesses.',
    overview:
      'SPHILA Logistics handles the physical side of commerce — warehousing, pick-and-pack, courier and last-mile delivery — with direct integration for ProductStore and MarketPlace sellers.',
    heroImage:
      'https://images.unsplash.com/photo-1586528116311-ad8dd3c8310d?auto=format&fit=crop&w=1600&q=80',
    featuredImage:
      'https://images.unsplash.com/photo-1586528116311-ad8dd3c8310d?auto=format&fit=crop&w=1200&q=80',
    industries: ['E-commerce', 'Retail', 'Agriculture', 'Manufacturing'],
    services: [
      { id: 'courier', name: 'Courier', description: 'Same-day and next-day parcel delivery.', icon: 'mdi-truck-delivery' },
      { id: 'last-mile', name: 'Last-mile Delivery', description: 'Delivery for ProductStore and MarketPlace orders.', icon: 'mdi-package-variant' },
      { id: 'warehousing', name: 'Warehousing', description: 'Storage, stock control and pick-and-pack.', icon: 'mdi-warehouse' },
    ],
    faqs: [
      { question: 'Do you integrate with ProductStore?', answer: 'Yes. ProductStore orders can be dispatched directly to SPHILA Logistics.' },
    ],
  },
  construction: {
    key: 'construction',
    name: 'SPHILA Construction',
    shortName: 'Construction',
    slug: 'construction',
    icon: 'mdi-hard-hat',
    accent: '#d97706',
    description:
      'Building, renovations and property maintenance for residential and commercial clients.',
    overview:
      'SPHILA Construction delivers building and renovation projects on time and on budget — new builds, extensions, renovations, paving and fencing, plus ongoing property maintenance.',
    heroImage:
      'https://images.unsplash.com/photo-1504307651254-35680f356dfd?auto=format&fit=crop&w=1600&q=80',
    featuredImage:
      'https://images.unsplash.com/photo-1504307651254-35680f356dfd?auto=format&fit=crop&w=1200&q=80',
    industries: ['Homeowners', 'Commercial Property', 'Estates', 'Government'],
    services: [
      { id: 'builds', name: 'New Builds & Extensions', description: 'Residential and commercial building projects.', icon: 'mdi-office-building' },
      { id: 'renovations', name: 'Renovations', description: 'Kitchens, bathrooms and full home renovations.', icon: 'mdi-home-edit' },
      { id: 'fencing', name: 'Paving & Fencing', description: 'Paving, walls, fencing and gates.', icon: 'mdi-hammer-wrench' },
    ],
    faqs: [
      { question: 'Do you handle plans and approvals?', answer: 'We work with architects to manage plans and municipal approvals.' },
    ],
  },
  media: {
    key: 'media',
    name: 'SPHILA Media',
    shortName: 'Media',
    slug: 'media',
    icon: 'mdi-camera',
    accent: '#db2777',
    description:
      'Photography, video, branding and social media for businesses and events.',
    overview:
      'SPHILA Media creates the content businesses need — photography, video production, drone footage, branding and social media management — for clients and for every SPHILA division.',
    heroImage:
      'https://images.unsplash.com/photo-1492691527719-9d1e07e534b4?auto=format&fit=crop&w=1600&q=80',
    featuredImage:
      'https://images.unsplash.com/photo-1492691527719-9d1e07e534b4?auto=format&fit=crop&w=1200&q=80',
    industries: ['Small Business', 'Corporate', 'Events', 'Hospitality'],
    services: [
      { id: 'photo', name: 'Photography', description: 'Product, corporate and event photography.', icon: 'mdi-camera' },
      { id: 'video', name: 'Video Production', description: 'Adverts, corporate videos and event highlights.', icon: 'mdi-video' },
      { id: 'drone', name: 'Drone Footage', description: 'Aerial photo and video.', icon: 'mdi-drone' },
      { id: 'branding', name: 'Branding & Design', description: 'Logos, brand identity and print design.', icon: 'mdi-palette' },
      { id: 'social', name: 'Social Media', description: 'Content calendars and account management.', icon: 'mdi-instagram' },
    ],
    faqs: [
      { question: 'Do you cover events?', answer: 'Yes. Photo and video coverage pairs well with SPHILA Events.' },
    ],
  },
}
