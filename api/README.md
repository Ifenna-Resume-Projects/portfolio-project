# API

Spring Boot service that serves the files in `../content` as JSON.

| Package | Job |
|---|---|
| `content` | Finds files, splits front matter from text and checks required fields |
| `navigation` | Nav bar links |
| `profile` | `profile.yml`: bio, links, skills, experience and education |
| `project` | Projects and their journals |
| `web` | Serves the React build, so refreshing a page like `/projects/x` works |

- **Content is loaded once, at startup.** Gradle copies `../content` into the jar, so restart after editing it.
- **Invalid content stops the app.** `ApiTest` loads the real content, so CI catches mistakes before they are published.
- **Controllers only handle HTTP.** Rules such as tag filtering and ordering live in the service and repository.

Settings are in `application.properties`. `PORT` changes the port, and the default is 8080.
