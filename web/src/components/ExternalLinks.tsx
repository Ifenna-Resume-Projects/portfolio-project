import type { Link } from '../types/content'

export function ExternalLinks({ links }: { links: Link[] }) {
  if (links.length === 0) return null
  return (
    <ul className="buttons">
      {links.map((link) => (
        <li key={link.url}><a className="button" href={link.url}>{link.label}</a></li>
      ))}
    </ul>
  )
}
