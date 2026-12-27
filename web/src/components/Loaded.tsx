import type { ReactNode } from 'react'
import type { ApiState } from '../hooks/useApi'

type Props<T> = {
  state: ApiState<T>
  what: string
  children: (data: T) => ReactNode
}

/** Shows a loading or error message until the data is ready. */
export function Loaded<T>({ state, what, children }: Props<T>) {
  if (state.loading) return <p className="muted" role="status">Loading {what}…</p>
  if (state.error || state.data === undefined) {
    return <p className="error" role="alert">Could not load {what}. Please refresh to try again.</p>
  }
  return children(state.data)
}
