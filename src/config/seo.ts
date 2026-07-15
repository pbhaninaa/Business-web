import { company } from './company'

export const defaultSeo = {
  titleTemplate: '%s · SPHILA Group',
  defaultTitle: `${company.legalName}`,
  description: company.description,
  siteName: company.shortName,
  locale: 'en_ZA',
  type: 'website',
}

export interface PageSeo {
  title: string
  description: string
}
