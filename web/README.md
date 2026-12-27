# Web

React and TypeScript site, built with Vite.

| Folder in `src/` | Job |
|---|---|
| `types` | The shape of each API response |
| `api/client.ts` | The only place that calls `fetch`; turns failed requests into errors |
| `hooks` | `useApi` tracks data, loading and errors; `queries.ts` lists every API path |
| `components` | Shared pieces such as the nav bar and project card |
| `pages` | One component per route |

`Loaded` shows the loading or error message for any request, so pages only describe the finished state.

With `VITE_STATIC_API=true`, requests go to saved files such as `/api/projects.json` instead of a live API. `../scripts/build-static.sh` sets it.
