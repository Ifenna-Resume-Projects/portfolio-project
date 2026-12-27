import { useEffect, useState } from 'react'
import { get } from '../api/client'

export type ApiState<T> = {
  data?: T
  error?: Error
  loading: boolean
}

/** Loads `path` and reloads when it changes. A late response for an old path is ignored. */
export function useApi<T>(path: string): ApiState<T> {
  const [result, setResult] = useState<{ path: string; data?: T; error?: Error }>()

  useEffect(() => {
    const controller = new AbortController()
    get<T>(path, controller.signal)
      .then((data) => {
        if (!controller.signal.aborted) setResult({ path, data })
      })
      .catch((error: Error) => {
        if (!controller.signal.aborted) setResult({ path, error })
      })
    return () => controller.abort()
  }, [path])

  if (result?.path !== path) return { loading: true }
  return { data: result.data, error: result.error, loading: false }
}
