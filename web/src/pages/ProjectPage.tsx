import Markdown from 'react-markdown'
import { Link, useParams } from 'react-router'
import { ApiError } from '../api/client'
import { ExternalLinks } from '../components/ExternalLinks'
import { JournalEntryView } from '../components/JournalEntryView'
import { Loaded } from '../components/Loaded'
import { StatusBadge } from '../components/StatusBadge'
import { TagList } from '../components/TagList'
import { useProject, useProjectJournal } from '../hooks/queries'
import { NotFoundPage } from './NotFoundPage'

export function ProjectPage() {
  const { slug = '' } = useParams()
  const project = useProject(slug)
  const journal = useProjectJournal(slug)

  if (project.error instanceof ApiError && project.error.status === 404) return <NotFoundPage />

  return (
    <>
      <p><Link to="/projects">← All projects</Link></p>
      <Loaded state={project} what="project">
        {(item) => (
          <>
            <title>{`${item.title} · Ifenna Ekwunife`}</title>
            <h1>{item.title}</h1>
            <StatusBadge status={item.status} />
            <p className="headline">{item.summary}</p>
            <TagList tags={item.tags} />
            <ExternalLinks links={item.links} />
            <div className="prose"><Markdown>{item.body}</Markdown></div>
            <Loaded state={journal} what="journal">
              {(entries) => entries.length > 0 && (
                <section>
                  <h2>Journal</h2>
                  {entries.map((entry) => <JournalEntryView key={entry.id} entry={entry} />)}
                </section>
              )}
            </Loaded>
          </>
        )}
      </Loaded>
    </>
  )
}
