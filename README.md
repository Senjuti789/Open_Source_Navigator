# 🧭 Open Source Navigator

A command-line tool written in Java that helps newcomers find where to start contributing to an open-source project.

Starting to contribute is hard: you pick a repository, then face hundreds of issues and thousands of lines of code with no idea where to begin. Open Source Navigator takes a GitHub repository, reads its open issues, scores them by priority, difficulty and estimated time, and recommends the ones that fit what you want to do. It can also scan a local clone and show how its classes and files depend on each other, so you know what a change might touch.

## 📑 Table of contents

- [Features](#-features)
- [How it works](#-how-it-works)
- [Getting started](#-getting-started)
- [Strengths](#-strengths)
- [Concepts used and where](#-concepts-used-and-where)
- [Limitations](#-limitations)
- [Future plan: adding AI](#-future-plan-adding-ai)
- [Project structure](#-project-structure)
- [Tests](#-tests)
- [License](#-license)
- [Contributing](#-contributing)


## ✨ Features

**🐞 GitHub issue recommendations** (menu 1 to 6)
- Fix a bug, add a feature, work on documentation, write or improve tests, or find a first contribution
- Each issue becomes a task with a priority (High / Medium / Low), a difficulty (Easy / Medium / Hard), an estimated time and a score
- The top five tasks are shown, best first
- Analyze one specific issue by keyword

**🔍 Local repository analysis** (menu 7 and 8)
- File report: names, sizes, line counts, extensions, grouped and sorted
- Import listing for every Java file
- Class dependency graph with direct and indirect dependencies
- File level and folder level dependency reports
- Analyze a single file

**📊 Repository overview**
- Name, URL, owner, main language and visibility, fetched live from the GitHub API

## 🔧 How it works

    GitHub URL  ->  GitHub API  ->  JSON  ->  issue list  ->  filter by goal
                                                                  |
                                              priority + difficulty + time
                                                                  |
                                                      score  ->  sort  ->  top 5


1. You enter a repository name and URL. The URL is validated (HTTPS, `github.com`, `owner/repo`).
2. The tool calls the GitHub REST API for the repository and for its open issues. Pull requests are filtered out.
3. Each issue is matched against keyword lists for the goal you picked (bug, feature, docs, tests, first issue), checking labels first, then the title.
4. Matching issues are turned into tasks. Priority, difficulty and time are estimated from words in the title and body, then added into a score (higher priority, easier work and shorter time all score higher).
5. Tasks are sorted by score and the top five are printed.

## 🚀 Getting started

### 📋 Requirements

- Java 17 or newer
- Maven 3.6 or newer
- A GitHub personal access token (strongly recommended, see [GitHub token](#-github-token-recommended))

### ▶ Build and run

    git clone https://github.com/Senjuti789/Open_Source_Navigator.git
    cd Open_Source_Navigator
    mvn compile
    java -cp target/classes com.navigator.main


Enter a repository name and a GitHub URL such as `https://github.com/google/gson`. The main menu then appears:

    1. Fix a Bug
    2. Add a New Feature
    3. Work on Documentation
    4. Write or Improve Tests
    5. Find My First Contribution
    6. Analyze a Specific Issue
    7. Analyze a Specific File
    8. Analyze Entire Repository
    9. Exit


Options 7 and 8 work on files on your own computer, so clone the repository first and give the tool the local path.

### 🔑 GitHub token (recommended)

Without a token, the GitHub API allows only **60 requests per hour per IP address**. That limit is shared by everyone on the same network (home broadband, campus, mobile data), so the tool can fail straight away with an error like this:

    Repository API Error: 403
    API rate limit exceeded for ...


With a token the limit is **5,000 requests per hour**, tied to your own account. To get one:

1. On GitHub open **Settings → Developer settings → Personal access tokens → Tokens (classic) → Generate new token (classic)**.
2. Give it a name and an expiry, leave every permission box **unticked** (reading public repositories needs none), and click **Generate token**.
3. Copy the token. GitHub shows it only once.

Then set it as the `GITHUB_TOKEN` environment variable before running.

Windows (cmd):

    set GITHUB_TOKEN=your_token_here


macOS / Linux:

    export GITHUB_TOKEN=your_token_here


In IntelliJ IDEA: **Run → Edit Configurations → Environment variables**, then add `GITHUB_TOKEN=your_token_here`.

The token is read from the environment only and is never stored in the code. Never share it or commit it to GitHub.

## 💪 Strengths

- 🟢 **Zero setup for the user.** One command, a URL, and a menu. No account is required to start.
- 🌐 **Real data.** Recommendations come from the live GitHub API, not a stored list.
- 🎯 **Goal-based.** The same repository gives different results for bugs, docs, tests or a first contribution.
- 💡 **Explainable.** Every recommendation has a visible priority, difficulty, time and score, and the scoring rules are short and readable. There is no black box.
- 🕸 **Shows the impact of a change.** The dependency analysis tells you which classes and files a file depends on, directly and indirectly.
- 🪶 **Light and simple.** Only one dependency (Gson), plain Java and Maven.
- 🔒 **Safe with secrets.** The token comes from an environment variable and is never written to disk or code.
- ✅ **Tested.** The task analysis and scoring logic have unit tests (JUnit 5).

## 🧠 Concepts used and where

| Concept | Where it is used |
|---|---|
| Abstract class and abstract method | `app/repository.java` |
| Inheritance | `app/githubrepo.java` extends `repository` |
| Interface | `app/repoanalyzer.java`, implemented by `githubrepo` |
| Method overloading | `showIssues(...)` in `main.java` |
| Multithreading (`Thread`, `join`) | `StartupThread` in `main.java` |
| Collections (`ArrayList`, `HashMap`) | `dependency/dep_graph.java`, `dependency/direct_indirect_dep.java`, `scanner/filescanner.java`, `github/issue_parser.java` |
| Sorting (`Comparator`, `Collections.sort`) | `planner/testsco.java`, `scanner/filescanner.java` |
| Recursion (folder walking) | `scanner/filescanner.java`, `dependency/importanalyzer.java` |
| Graph (adjacency list) and DFS traversal with a visited list| `dependency/dep_graph.java`, `dependency/direct_indirect_dep.java` |
| File I/O (`BufferedReader`, try-with-resources) | `scanner/filescanner.java`, `dependency/importanalyzer.java`, `dependency/direct_indirect_dep.java` |
| HTTP client (`java.net.http.HttpClient`) | `github/github_api.java` |
| JSON parsing (Gson) | `main.java`, `github/issue_parser.java` |
| Environment variables | `github/github_api.java` (`GITHUB_TOKEN`) |
| Rule-based scoring | `planner/taskanalyzer.java`, `planner/testsco.java`, `github/issue_rec.java` |
| Input validation and exception handling | `main.java` (URL validation, menu input) |
| Unit testing (JUnit 5) | `src/test/java/com/navigator/AppTest.java` |

## 🚧 Limitations

This is an honest list of what the tool does not do yet.

- **Keyword based, not understanding based.** Matching and scoring look for words such as "bug", "typo" or "crash". An issue titled "Simple crash on startup" is read as both easy and high priority. It can misjudge issues that use unusual wording.
- **First 100 open issues only.** The tool asks the API for one page of up to 100 issues and does not paginate. Very large repositories are only partly covered.
- **Difficulty and time are guesses.** They come from a few fixed words, not from the size or complexity of the real change.
- **Dependency analysis is Java only.** It reads source text line by line for `import`, `extends` and `implements`. It is not a full parser, so wildcard imports or unusual formatting can be missed. Other languages are not analyzed.
- **Local analysis needs a local clone.** The GitHub part and the local-folder part are separate; the tool does not clone the repository for you.
- **Rate limits.** Without a token, GitHub allows only 60 requests per hour per IP address, shared with everyone on the same network, so the tool may stop with a 403 error. Set `GITHUB_TOKEN` to avoid this.
- **Console only.** There is no graphical or web interface.
- **No saved history or user profile.** It does not remember who you are or what you already tried.
- **Test coverage is small.** The planner logic is tested, but the GitHub, scanner and dependency code are not yet.
- **Fixed startup delays.** The repository summary at startup is printed with deliberate pauses.

## 🤖 Future plan: adding AI

The current scoring is rule based. The plan is to add AI on top of it, keeping the rule-based mode as a fallback so the tool still works offline and without an API key.

1. **Understand issues, not just keywords.** Send an issue's title, body and labels to a language model to classify it (bug, feature, docs, tests), judge the real difficulty, and estimate time, replacing the fixed word lists.
2. **Plain-language summaries.** Explain an issue in a few simple sentences for a beginner, including what the problem is and what a fix would involve.
3. **Link issues to code.** Combine the dependency graph with code embeddings to suggest which files and classes an issue most likely touches, and what else they depend on.
4. **Personalized recommendations.** Ask the user for their skills and time (for example "Java, 2 hours a week") and rank issues for that person.
5. **"Where do I start?" for a codebase.** Generate a short guided tour of a repository: main entry points, key packages and a suggested reading order.
6. **Contribution help.** Draft a first reply to an issue, a branch name and a pull request description to make the first contribution less intimidating.
7. **Safety and cost.** Read the API key from an environment variable, send only issue text and never secrets, cache results, and make AI optional.

🛠 Other planned improvements:

- Page through all issues, not only the first 100
- Support more languages in the dependency analysis (Python, JavaScript)
- Clone a repository automatically for local analysis
- Add more unit tests and a GitHub Actions workflow
- Rename classes to standard Java naming (PascalCase) and tidy the package layout
- A simple web or desktop interface

## 📁 Project structure

    src/main/java/com/navigator/
      app/         repository information (abstract class, interface, implementation)
      dependency/  import, class, file and folder dependency analyzers
      github/      GitHub API client, issue parsing and recommendation
      planner/     task analysis, scoring and reports
      scanner/     local file and folder scanning
      main.java    command-line entry point and menu
    src/test/java/com/navigator/
      AppTest.java unit tests for task analysis and scoring


## 🧪 Tests

    mvn test


## 📄 License

MIT. See [LICENSE](LICENSE).

## 🤝 Contributing

Contributions, issues, and feature requests are welcome! Feel free to check the [issues page](https://github.com).

## 👩‍💻 Author

Senjuti Roy ([@Senjuti789](https://github.com/Senjuti789))

Thanks for visiting! 🚀✨
