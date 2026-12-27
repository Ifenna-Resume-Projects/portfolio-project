import { cleanup, fireEvent, render, screen } from '@testing-library/react'
import { MemoryRouter } from 'react-router'
import { afterEach, beforeEach, expect, test, vi } from 'vitest'
import App from './App'

const summary = (slug: string, title: string, tags: string[]) => ({
  slug, title, tags, summary: 'Summary', status: 'shipped',
})

const responses: Record<string, unknown> = {
  '/api/navigation': [{ label: 'Home', path: '/' }, { label: 'Projects', path: '/projects' }],
  '/api/projects': [summary('one', 'Project One', ['Java']), summary('two', 'Project Two', ['C++'])],
  '/api/projects/one': { ...summary('one', 'Project One', ['Java']), links: [], body: '## Details' },
  '/api/projects/one/journal': [
    { id: 'one-1', projectSlug: 'one', projectTitle: 'Project One', date: '2026-01-31', title: 'First note', body: 'Text' },
  ],
}

const fetchMock = vi.fn<(path: string) => Promise<Response>>()

beforeEach(() => {
  fetchMock.mockReset().mockImplementation(async (path) =>
    path in responses ? Response.json(responses[path]) : new Response('{}', { status: 404 }))
  vi.stubGlobal('fetch', fetchMock)
  // Current browsers return a Promise here, which must not reach React as an effect's cleanup.
  vi.stubGlobal('scrollTo', vi.fn(async () => {}))
})
afterEach(() => {
  cleanup()
  vi.unstubAllGlobals()
})

const open = (path: string) => render(<MemoryRouter initialEntries={[path]}><App /></MemoryRouter>)

test('nav bar shows loading, then the links from the API', async () => {
  open('/projects')
  expect(screen.getByText('Loading menu…')).toBeTruthy()
  expect((await screen.findByRole('link', { name: 'Projects' })).getAttribute('aria-current')).toBe('page')
})

test('nav bar shows an error when the API is down', async () => {
  fetchMock.mockImplementation(async () => new Response('', { status: 502 }))
  open('/nowhere')
  expect((await screen.findByRole('alert')).textContent).toContain('Could not load menu')
})

test('nav links change the page without a refresh', async () => {
  open('/projects/one')
  await screen.findByRole('heading', { name: 'Project One' })
  fireEvent.click(await screen.findByRole('link', { name: 'Projects' }))
  expect(await screen.findByRole('heading', { name: 'Projects' })).toBeTruthy()
  fireEvent.click(screen.getByRole('link', { name: 'Home' }))
  expect((await screen.findByRole('link', { name: 'Home' })).getAttribute('aria-current')).toBe('page')
})

test('projects can be filtered by tag', async () => {
  open('/projects')
  fireEvent.click(await screen.findByRole('button', { name: 'C++' }))
  expect(screen.queryByText('Project One')).toBeNull()
  expect(screen.getByText('Project Two')).toBeTruthy()
})

test('a project page shows its body and journal without shifting the date', async () => {
  open('/projects/one')
  expect(await screen.findByRole('heading', { name: 'Details' })).toBeTruthy()
  expect(await screen.findByText('First note')).toBeTruthy()
  expect(screen.getByText('January 31, 2026')).toBeTruthy()
})

test('an unknown project shows the not found page', async () => {
  open('/projects/nope')
  expect(await screen.findByRole('heading', { name: 'Page not found' })).toBeTruthy()
})

test('an HTML reply from a static host counts as not found', async () => {
  fetchMock.mockImplementationOnce(async () => Response.json([]))
  fetchMock.mockImplementationOnce(async () =>
    new Response('<!doctype html>', { headers: { 'content-type': 'text/html' } }))
  open('/projects/anything')
  expect(await screen.findByRole('heading', { name: 'Page not found' })).toBeTruthy()
})
