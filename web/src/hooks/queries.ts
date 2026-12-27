import type { JournalEntry, Profile, Project, ProjectSummary } from '../types/content'
import type { NavItem } from '../types/navigation'
import { useApi } from './useApi'

// Every API path the site uses, in one place.
export const useNavigation = () => useApi<NavItem[]>('/api/navigation')
export const useProfile = () => useApi<Profile>('/api/profile')
export const useProjects = () => useApi<ProjectSummary[]>('/api/projects')
export const useProject = (slug: string) =>
  useApi<Project>(`/api/projects/${encodeURIComponent(slug)}`)
export const useProjectJournal = (slug: string) =>
  useApi<JournalEntry[]>(`/api/projects/${encodeURIComponent(slug)}/journal`)
export const useJournal = () => useApi<JournalEntry[]>('/api/journal')
