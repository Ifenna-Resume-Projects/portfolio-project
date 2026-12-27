/// <reference types="vite/client" />

interface ImportMetaEnv {
  /** 'true' when the site is published with saved API responses instead of a running server. */
  readonly VITE_STATIC_API?: string
}
