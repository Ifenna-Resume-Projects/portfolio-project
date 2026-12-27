import { JournalEntryView } from '../components/JournalEntryView'
import { Loaded } from '../components/Loaded'
import { useJournal } from '../hooks/queries'

export function JournalPage() {
  const journal = useJournal()
  return (
    <>
      <title>Journal · Ifenna Ekwunife</title>
      <h1>Journal</h1>
      <p className="headline">Notes from building each project, newest first.</p>
      <Loaded state={journal} what="journal">
        {(entries) => entries.length === 0
          ? <p>No entries yet.</p>
          : entries.map((entry) => <JournalEntryView key={entry.id} entry={entry} showProject />)}
      </Loaded>
    </>
  )
}
