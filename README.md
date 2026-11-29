# Open Source Navigator

A command-line tool written in Java that helps newcomers find where to start contributing to an open-source project. Give it a GitHub repository and it analyzes the repo and its open issues, then suggests what to work on.

## Features

- Fetches repository details (owner, language, visibility) from the GitHub API
- Recommends GitHub issues by goal: fix a bug, add a feature, improve documentation, write tests, or find a first contribution
- Analyzes a specific issue or a specific file
- Scans a local repository: file counts, line counts, grouped and sorted file report
- Dependency analysis: imports, class dependencies, direct and indirect dependencies, file and folder level dependencies

## Requirements

- Java 17 or newer
- Maven 3.6 or newer
- (Optional) A GitHub personal access token, to avoid API rate limits

## Build and run

```bash
git clone https://github.com/Senjuti789/open-source-navigator.git
cd open-source-navigator
mvn compile
java -cp target/classes com.navigator.main
```

You will be asked for a repository name and a GitHub repository URL (for example `https://github.com/owner/repo`), and then a menu appears:

```
1. Fix a Bug
2. Add a New Feature
3. Work on Documentation
4. Write or Improve Tests
5. Find My First Contribution
6. Analyze a Specific Issue
7. Analyze a Specific File
8. Analyze Entire Repository
9. Exit
```

### GitHub token (optional)

Unauthenticated GitHub API requests have a low rate limit. To raise it, set the `GITHUB_TOKEN` environment variable before running.

Windows (cmd):
```
set GITHUB_TOKEN=your_token_here
```

macOS / Linux:
```bash
export GITHUB_TOKEN=your_token_here
```

The token is read from the environment only and is never stored in the code.

## Tests

```bash
mvn test
```

## Project structure

```
src/main/java/com/navigator/
  app/         repository information and analysis
  dependency/  import, class, file and folder dependency analyzers
  github/      GitHub API client, issue parsing and recommendations
  planner/     task analysis and reports
  scanner/     local file and folder scanning
  main.java    command-line entry point
```

## License

MIT. See [LICENSE](LICENSE).

## Author

Senjuti Roy ([@Senjuti789](https://github.com/Senjuti789))
