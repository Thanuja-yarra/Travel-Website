# WanderWise Travel Website
1st trigger
2nd trigger

A sample Maven web project (packaged as a `.war`) used to learn Jenkins CI/CD
pipelines end-to-end: checkout → build → test → package → archive → deploy.

## Project structure

```
travel-website/
├── pom.xml                          # Maven build definition
├── Jenkinsfile                      # Declarative Jenkins pipeline
├── src/
│   ├── main/
│   │   ├── java/com/example/AppInfo.java
│   │   └── webapp/
│   │       ├── index.html           # Homepage
│   │       ├── error.html           # 404 / error page
│   │       └── css/style.css
│   └── test/java/com/example/AppInfoTest.java
└── .gitignore
```

## 1. Prerequisites

- Java 17+
- Maven 3.8+
- Git
- Jenkins (with the **Maven Integration** and **Pipeline** plugins installed)

## 2. Run it locally with Maven

```bash
mvn clean compile     # compile the code
mvn test               # run unit tests
mvn package             # build target/travel-website.war
```

You can preview the static pages directly by opening
`src/main/webapp/index.html` in a browser, or deploy the resulting `.war`
to any servlet container (Tomcat, Jetty, etc.).

## 3. Push this project to a Git repository

```bash
cd travel-website
git init
git add .
git commit -m "Initial commit: travel website with Maven + Jenkins pipeline"

# Create an empty repo on GitHub/GitLab first, then:
git branch -M main
git remote add origin https://github.com/<your-username>/travel-website.git
git push -u origin main
```

## 4. Set up the Jenkins pipeline job

1. In Jenkins: **New Item** → name it `travel-website` → choose **Pipeline** → OK.
2. Under **Pipeline**, set **Definition** to `Pipeline script from SCM`.
3. **SCM**: Git → paste your repository URL → set branch to `*/main`.
4. **Script Path**: `Jenkinsfile` (already the default).
5. Under **Manage Jenkins → Tools**, configure a Maven installation named
   `Maven3` and a JDK installation named `JDK17` — these names must match
   the `tools {}` block in the Jenkinsfile.
6. Save, then click **Build Now**.

## 5. What the pipeline does

| Stage            | Purpose                                              |
|-------------------|-------------------------------------------------------|
| Checkout          | Pulls the latest code from Git                        |
| Build             | `mvn clean compile` — compiles Java sources            |
| Test              | `mvn test` — runs JUnit tests, publishes results        |
| Package           | `mvn package` — builds `target/travel-website.war`     |
| Archive Artifact  | Saves the `.war` as a downloadable Jenkins build artifact |
| Deploy            | Placeholder for copying the WAR to Tomcat/K8s/etc.      |

## Notes on file names

You asked for `readme.txt`, `index.txt`, and `error.txt`. This project uses
`README.md` (renders nicely on GitHub/GitLab) and `index.html` / `error.html`
(so they actually work as web pages in a browser). If you specifically need
plain `.txt` versions instead, just say so and they can be renamed.
