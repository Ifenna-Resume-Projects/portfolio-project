# Updating the site

How to add projects and change what the site shows.

- [Hosting](deploy.md)
- [Why the site is a static snapshot](decisions/001-static-snapshot.md)

## Add a project

1. Start a branch:

   ```bash
   git switch main && git pull
   git switch -c content/my-project
   ```

2. Create `content/projects/my-project/project.md`. The folder name becomes the address, `/projects/my-project`, so use lowercase words joined by hyphens.

   ```markdown
   ---
   title: My Project
   summary: One sentence on what it does and for whom.
   tags: [Java, React]
   status: building
   order: 5
   links:
     - { label: Live app, url: "https://example.com" }
     - { label: Code, url: "https://github.com/me/my-project" }
   ---
   ## What it does

   A short paragraph.

   ## How it is built

   - **Part:** what you did, and the measured result.
   ```

   | Field | Rules |
   |---|---|
   | `title`, `summary`, `tags` | Required. Reuse existing tag spellings so filters group correctly |
   | `status` | Required: `idea`, `building`, `shipped` or `parked` |
   | `order` | Optional. Lowest comes first, and projects without one go last. The home page shows the first four |
   | `links` | Optional. Addresses must start with `https://`. Leave out links to private repos |

   Put quotes around text that contains a colon followed by a space.

3. Preview it by running the site ([how](../README.md#run-it-locally)). Restart the API after changing content.

4. Publish it:

   ```bash
   git add content
   git commit -m "Add My Project"
   git push -u origin content/my-project
   gh pr create --fill
   gh pr checks --watch
   gh pr merge --merge --delete-branch
   ```

   CI fails and names the file if something is missing or misspelled. Merging publishes the site.

## Other updates

| To change | Edit |
|---|---|
| A project's status or links | Its `project.md` |
| Journal | Add `content/projects/<project>/journal/2026-01-31-short-title.md` with a `title` in the front matter and text below it |
| Bio, skills, jobs, education, contact links | `content/profile.yml` |
| Nav bar links | `NavigationService.java`, plus a route in `web/src/App.tsx` for a new page |

When a project is finished, set `status: shipped`, add its links and give it a low `order`.
