import { Link } from 'react-router'
import { ExternalLinks } from '../components/ExternalLinks'
import { Loaded } from '../components/Loaded'
import { ProjectCard } from '../components/ProjectCard'
import { useProfile, useProjects } from '../hooks/queries'

export function HomePage() {
  const profile = useProfile()
  const projects = useProjects()
  return (
    <>
      <title>Ifenna Ekwunife</title>
      <Loaded state={profile} what="profile">
        {(me) => (
          <section className="hero">
            <h1>{me.name}</h1>
            <p className="headline">{me.headline}</p>
            <p>{me.bio}</p>
            <ExternalLinks links={me.links} />
          </section>
        )}
      </Loaded>

      <section>
        <div className="section-title">
          <h2>Projects</h2>
          <Link to="/projects">All projects</Link>
        </div>
        <Loaded state={projects} what="projects">
          {(items) => (
            <div className="grid">
              {items.slice(0, 4).map((project) => <ProjectCard key={project.slug} project={project} />)}
            </div>
          )}
        </Loaded>
      </section>

      {profile.data && (
        <>
          <section>
            <h2>Experience</h2>
            {profile.data.experience.map((job) => (
              <article className="record" key={job.organization + job.period}>
                <h3>{job.role}</h3>
                <p>{job.organization}, {job.location}</p>
                <p className="muted">{job.period}</p>
                <ul>{job.highlights.map((text) => <li key={text}>{text}</li>)}</ul>
              </article>
            ))}
          </section>
          <section>
            <h2>Education</h2>
            {profile.data.education.map((study) => (
              <article className="record" key={study.school}>
                <h3>{study.program}</h3>
                <p>{study.school}, {study.location}</p>
                <p className="muted">{study.period}</p>
              </article>
            ))}
          </section>
          <section>
            <h2>Skills</h2>
            <dl className="skills">
              {profile.data.skills.map((group) => (
                <div key={group.name}>
                  <dt>{group.name}</dt>
                  <dd>{group.items.join(', ')}</dd>
                </div>
              ))}
            </dl>
          </section>
        </>
      )}
    </>
  )
}
