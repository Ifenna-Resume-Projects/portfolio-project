import { useSearchParams } from 'react-router'
import { Loaded } from '../components/Loaded'
import { ProjectCard } from '../components/ProjectCard'
import { useProjects } from '../hooks/queries'
import type { ProjectSummary } from '../types/content'

export function ProjectsPage() {
  const projects = useProjects()
  return (
    <>
      <title>Projects · Ifenna Ekwunife</title>
      <h1>Projects</h1>
      <Loaded state={projects} what="projects">
        {(items) => <FilteredProjects projects={items} />}
      </Loaded>
    </>
  )
}

// Filters here instead of calling the API's ?tag= filter: the full list is already loaded for the buttons.
function FilteredProjects({ projects }: { projects: ProjectSummary[] }) {
  const [params, setParams] = useSearchParams()
  const selected = params.get('tag')
  const tags = [...new Set(projects.flatMap((project) => project.tags))].sort()
  const shown = selected ? projects.filter((project) => project.tags.includes(selected)) : projects

  return (
    <>
      <div className="filters" role="group" aria-label="Filter by technology">
        <button type="button" aria-pressed={!selected} onClick={() => setParams({})}>All</button>
        {tags.map((tag) => (
          <button key={tag} type="button" aria-pressed={tag === selected} onClick={() => setParams({ tag })}>
            {tag}
          </button>
        ))}
      </div>
      {shown.length === 0 && <p>No projects use “{selected}”.</p>}
      <div className="grid">
        {shown.map((project) => <ProjectCard key={project.slug} project={project} />)}
      </div>
    </>
  )
}
