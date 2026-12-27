import { useEffect } from 'react'
import { Route, Routes, useLocation } from 'react-router'
import { NavBar } from './components/NavBar'
import { HomePage } from './pages/HomePage'
import { JournalPage } from './pages/JournalPage'
import { NotFoundPage } from './pages/NotFoundPage'
import { ProjectPage } from './pages/ProjectPage'
import { ProjectsPage } from './pages/ProjectsPage'

export default function App() {
  const { pathname } = useLocation()
  useEffect(() => {
    // Keep the braces: scrollTo returns a Promise in current browsers, and React would treat it as a cleanup.
    window.scrollTo(0, 0)
  }, [pathname])

  return (
    <>
      <NavBar />
      <main className="container">
        <Routes>
          <Route path="/" element={<HomePage />} />
          <Route path="/projects" element={<ProjectsPage />} />
          <Route path="/projects/:slug" element={<ProjectPage />} />
          <Route path="/journal" element={<JournalPage />} />
          <Route path="*" element={<NotFoundPage />} />
        </Routes>
      </main>
      <footer className="container muted">Built with React and Spring Boot.</footer>
    </>
  )
}
