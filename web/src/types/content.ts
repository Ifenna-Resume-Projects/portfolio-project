export type Link = {
  label: string
  url: string
}

export type ProjectStatus = 'idea' | 'building' | 'shipped' | 'parked'

export type ProjectSummary = {
  slug: string
  title: string
  summary: string
  tags: string[]
  status: ProjectStatus
}

export type Project = ProjectSummary & {
  links: Link[]
  body: string
}

export type JournalEntry = {
  id: string
  projectSlug: string
  projectTitle: string
  /** ISO date, such as 2026-01-31 */
  date: string
  title: string
  body: string
}

export type Profile = {
  name: string
  headline: string
  bio: string
  links: Link[]
  skills: { name: string; items: string[] }[]
  experience: {
    organization: string
    role: string
    location: string
    period: string
    highlights: string[]
  }[]
  education: { school: string; program: string; location: string; period: string }[]
}
