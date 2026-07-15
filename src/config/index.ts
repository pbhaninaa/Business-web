import { divisionFeatures, type DivisionKey } from './features'
import { divisions, type DivisionDefinition } from './divisions'
import { hostedPlatforms } from './platforms'

export function isDivisionEnabled(key: DivisionKey): boolean {
  return Boolean(divisionFeatures[key])
}

export function getEnabledDivisions(): DivisionDefinition[] {
  return (Object.keys(divisions) as DivisionKey[])
    .filter((key) => isDivisionEnabled(key))
    .map((key) => divisions[key])
}

export function getDivisionBySlug(slug: string): DivisionDefinition | undefined {
  return getEnabledDivisions().find((d) => d.slug === slug)
}

export function getDivisionByKey(key: DivisionKey): DivisionDefinition | undefined {
  if (!isDivisionEnabled(key)) return undefined
  return divisions[key]
}

export function getAllEnabledServices() {
  return getEnabledDivisions().flatMap((division) =>
    division.services.map((service) => ({
      ...service,
      divisionKey: division.key,
      divisionName: division.name,
      divisionSlug: division.slug,
    })),
  )
}

/** Hosted SaaS platforms filtered to currently enabled divisions. */
export function getEnabledPlatforms() {
  return hostedPlatforms.filter((p) => isDivisionEnabled(p.divisionKey))
}

