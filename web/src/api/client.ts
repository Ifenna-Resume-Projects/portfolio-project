export class ApiError extends Error {
  readonly status: number

  constructor(status: number, path: string) {
    super(`GET ${path} failed with status ${status}`)
    this.status = status
  }
}

// The published site has no server: each response is a file such as /api/projects.json.
const suffix = import.meta.env.VITE_STATIC_API === 'true' ? '.json' : ''

export async function get<T>(path: string, signal?: AbortSignal): Promise<T> {
  const response = await fetch(path + suffix, { signal })
  if (!response.ok) {
    throw new ApiError(response.status, path)
  }
  // Static hosts answer unknown paths with index.html and status 200, so treat HTML as "not found".
  if (!response.headers.get('content-type')?.includes('json')) {
    throw new ApiError(404, path)
  }
  return (await response.json()) as T
}
