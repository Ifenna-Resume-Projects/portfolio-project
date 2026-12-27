import Markdown from 'react-markdown'
import { Link } from 'react-router'
import type { JournalEntry } from '../types/content'

// The date has no time zone, so format it as UTC to stop it shifting by a day.
const format = new Intl.DateTimeFormat('en-CA', { dateStyle: 'long', timeZone: 'UTC' })

export function JournalEntryView({ entry, showProject }: { entry: JournalEntry; showProject?: boolean }) {
  return (
    <article className="entry">
      <p className="muted">
        <time dateTime={entry.date}>{format.format(new Date(entry.date))}</time>
        {showProject && <> · <Link to={`/projects/${entry.projectSlug}`}>{entry.projectTitle}</Link></>}
      </p>
      <h3>{entry.title}</h3>
      <Markdown>{entry.body}</Markdown>
    </article>
  )
}
