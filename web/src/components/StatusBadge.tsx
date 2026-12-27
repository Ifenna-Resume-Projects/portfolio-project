import type { ProjectStatus } from '../types/content'

const labels: Record<ProjectStatus, string> = {
  idea: 'Idea',
  building: 'Building',
  shipped: 'Shipped',
  parked: 'Parked',
}

export function StatusBadge({ status }: { status: ProjectStatus }) {
  return <span className={`status status-${status}`}>{labels[status]}</span>
}
