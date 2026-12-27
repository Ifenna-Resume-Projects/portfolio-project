import { Link } from 'react-router'
import type { ProjectSummary } from '../types/content'
import { StatusBadge } from './StatusBadge'
import { TagList } from './TagList'

export function ProjectCard({ project }: { project: ProjectSummary }) {
  return (
    <article className="card">
      <div className="card-title">
        <h3><Link to={`/projects/${project.slug}`}>{project.title}</Link></h3>
        <StatusBadge status={project.status} />
      </div>
      <p>{project.summary}</p>
      <TagList tags={project.tags} />
    </article>
  )
}
