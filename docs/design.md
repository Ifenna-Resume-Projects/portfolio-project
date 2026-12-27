Portfolio design

The commands assume macOS, Linux, or Git Bash/WSL on Windows. They have not been run as a set. Application code is left for you to write.

Portfolio design

The portfolio is a React site backed by a small Spring Boot API that reads Markdown files from the repo. It needs no database: writing a journal entry is just a commit.

Requirements
Home page with a short bio, skills and links
Project list with tag filtering, and a detail page per project
Journal of build notes per project, including ones that never reach your resume
Each project has a status: idea, building, shipped or parked
Works on phones, loads fast, and has no admin login
Structure
text
portfolio/
api/                 Spring Boot (controller, service, content loader)
web/                 React + TypeScript (pages, components, api client)
content/projects/    one folder per project
macroledger/
project.md       title, summary, tags, status, links
journal/         one dated .md file per entry
docs/decisions/      short notes on why you chose things
.github/workflows/   CI
README.md
API
Method and path	Returns
GET /api/projects?tag=	Project summaries
GET /api/projects/{slug}	One project with its body
GET /api/projects/{slug}/journal	Entries, newest first
GET /api/navigation	Nav bar links, in display order
GET /api/profile	Name, bio, links, skills, experience and education
GET /api/journal	Entries from every project, newest first
GET /actuator/health	Health check for hosting
Decisions
Load content at startup into memory. Fail startup if a file is missing a required field.
Ship one deployable: copy the built React files into Spring Boot’s static resources. One service to host and no CORS setup. You will need a fallback so page refreshes on React routes work.
Trade-off: a static site would be cheaper to host. The API is there to show Spring Boot skills.
Update: the public site is now a static snapshot of the API. See docs/decisions/001-static-snapshot.md.
The nav bar, end to end

The nav bar asks Spring Boot for its links and draws them in React. Real sites often hard-code a nav bar, but it is a small way to learn the pattern every page will use.

text
Browser opens http://localhost:5173
NavBar renders (loading)
useNavigation()                       hook: holds data, loading, error
getNavigation()                     api function
GET /api/navigation
Vite proxy -> localhost:8080
NavigationController          receives the request
NavigationService           decides which links, in what order
<- 200 + JSON
NavBar renders again with the links
1. Agree the contract

Write this down first. Both sides are built to match it.

GET /api/navigation returns status 200 and:

json
[
{ "label": "Home", "path": "/" },
{ "label": "Projects", "path": "/projects" },
{ "label": "Journal", "path": "/journal" }
]

Rules
- Array order is display order. The front end does not sort.
- label and path are always present and never null. path starts with "/".
- No parameters, so there are no expected 4xx errors.
- On any non-2xx status, the front end shows its error state and ignores the body.

2. Back-end files

All under api/src/main/java/com/ifenna/portfolio/.

File	What you write	Why
navigation/NavItem.java	A record with label and path	The shape of one JSON object
navigation/NavigationService.java	A @Service with a method returning a list of NavItem	Keeps the data away from HTTP, so it can later come from files
navigation/NavigationController.java	A @RestController with one @GetMapping; take the service in the constructor	Turns the request into a method call; Spring converts the list to JSON

Stop and check before touching React: run curl -i http://localhost:8080/api/navigation.

3. Front-end files

All under web/src/.

File	What you write	Why
types/navigation.ts	A NavItem type with the same two fields	TypeScript checks your use of the data
api/client.ts	A generic get function: call fetch, throw if response.ok is false, parse JSON	fetch does not throw on 404 or 500 by itself
api/navigation.ts	getNavigation(), which uses the client	One place knows the URL
hooks/useNavigation.ts	State for items, loading and error; fetch in useEffect	Components stay about display
components/NavBar.tsx	Show loading, error or a NavLink per item, using path as the key	Handles all three states
App.tsx	NavBar above the routes	It stays put as pages change
main.tsx	Wrap App in BrowserRouter	NavLink needs a router around it
4. Test it
Open the browser’s Network tab and find the navigation request. Check its status and body.
Stop Spring Boot and reload. You should see your error state, not a blank page.
Add a fourth link in the service only, restart, and confirm it appears.
The pattern for every other feature
Write the contract: method, path, response, errors.
Back end: record, service, controller. Check with curl.
Front end: type, api function, hook, component.
Check the success, loading and failure states.

For the project list, repeat these steps with Project in place of NavItem. References: Spring REST guide, fetching in effects, React Router.

Setup commands

Run these from the folder where you keep code.

1. Check tools

You need JDK 21, Node 22.22.2 or newer, and Git. Spring Boot 4.2.0 requires Java 17 or newer.

bash
java -version
node -v
git --version
2. Create the repo
bash
mkdir portfolio && cd portfolio
git init -b main
mkdir -p content/projects/macroledger/journal docs/decisions
touch README.md content/projects/macroledger/project.md
3. Generate the backend

This asks Spring Initializr for a Gradle Java project and unpacks it into api/.

bash
curl -s https://start.spring.io/starter.tgz \
-d type=gradle-project -d language=java -d javaVersion=21 \
-d groupId=com.ifenna -d artifactId=portfolio -d name=portfolio \
-d dependencies=web,validation,actuator,devtools \
-d baseDir=api | tar -xzf -
4. Generate the frontend
bash
npm create vite@latest web -- --template react-ts
cd web
npm install
npm install react-router react-markdown
npm install -D vitest jsdom @testing-library/react @testing-library/dom
cd ..
5. Open in IntelliJ

Open the portfolio folder, then right-click api/build.gradle and choose Link Gradle Project. Set the project SDK to 21. If your edition lacks TypeScript support, edit web/ in VS Code.

6. Proxy API calls in development

In web/vite.config.ts, add this inside defineConfig({ ... }), next to plugins. It forwards /api requests from Vite to Spring Boot, so the browser sees one origin.

ts
server: { proxy: { '/api': 'http://localhost:8080' } },
7. Run both, in two terminals
bash
cd api && ./gradlew bootRun
bash
cd web && npm run dev

Check http://localhost:8080/actuator/health and http://localhost:5173.

8. First commit and push

The last command needs the GitHub CLI, signed in with gh auth login.

bash
git add .
git status
git commit -m "Scaffold portfolio api and web"
gh repo create portfolio --public --source=. --push
First tasks, with hints
Write project.md with front matter. Look up YAML front matter parsing in Java.
Return a hard-coded list from GET /api/projects. Read the Spring guide Building a RESTful Web Service.
Fetch and render that list in React. See react.dev/learn.
Replace the hard-coded list with a loader that reads content/. Decide how the built app will find those files.
Add detail and journal pages, then tests, then deploy.