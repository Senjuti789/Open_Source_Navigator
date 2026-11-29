
package com.navigator;

import java.io.File;
import java.net.URI;
import java.util.ArrayList;
import java.util.Scanner;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.navigator.app.githubrepo;
import com.navigator.app.repoanalyzer;
import com.navigator.scanner.filescanner;
import com.navigator.scanner.repositoryfolder;
import com.navigator.dependency.dependencyanalizer;
import com.navigator.dependency.importanalyzer;
import com.navigator.dependency.classdependencichack;
import com.navigator.dependency.direct_indirect_dep;
import com.navigator.dependency.filedependencyanalyzer;
import com.navigator.dependency.folderdependencyanalyzer;
import com.navigator.github.github_repo;
import com.navigator.github.github_api;
import com.navigator.github.github_issue;
import com.navigator.github.issue_parser;
import com.navigator.github.issue_rec;
import com.navigator.github.github_issue_report;
import com.navigator.planner.task;

public class main {

    static Scanner sc = new Scanner(System.in);
    static github_repo selectedrepo;
    static githubrepo repositoryinfo;

    static String ask(String message) {
        System.out.print(message);
        return sc.nextLine().trim();
    }

    public static void main(String[] args) {
        System.out.println("===== OPEN SOURCE NAVIGATOR =====");

        if (!setupRepository()) {
            sc.close();
            return;
        }

        StartupThread thread = new StartupThread();
        thread.start();

        try {
            thread.join();
        } catch (InterruptedException e) {
            System.out.println("Thread Interrupted!");
        }

        int choice = 0;

        while (choice != 9) {
            System.out.println("\n========== MAIN MENU ==========");
            System.out.println("1. Fix a Bug");
            System.out.println("2. Add a New Feature");
            System.out.println("3. Work on Documentation");
            System.out.println("4. Write or Improve Tests");
            System.out.println("5. Find My First Contribution");
            System.out.println("6. Analyze a Specific Issue");
            System.out.println("7. Analyze a Specific File");
            System.out.println("8. Analyze Entire Repository");
            System.out.println("9. Exit");

            try {
                choice = Integer.parseInt(ask("Enter your choice: "));

                if (choice >= 1 && choice <= 5) {
                    String[] actions = {"Fix a Bug", "Add a New Feature",
                            "Work on Documentation", "Write or Improve Tests",
                            "Find My First Contribution"};

                    System.out.println(actions[choice - 1] + " Selected.");
                    githubAnalysis(false, choice);

                } else if (choice == 6) {
                    githubAnalysis(true, 0);
                } else if (choice == 7) {
                    analyzeFile();
                } else if (choice == 8) {
                    analyzeRepository();
                } else if (choice == 9) {
                    System.out.println("Thank you for using Open Source Navigator.");
                } else {
                    System.out.println("Invalid choice! Enter 1-9.");
                }
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }

        sc.close();
    }

    static boolean setupRepository() {
        String projectName = ask("Enter Repository Name: ");
        String url = ask("Enter GitHub Repository URL: ");

        try {
            URI uri = URI.create(url);

            if (!"https".equalsIgnoreCase(uri.getScheme())
                    || !"github.com".equalsIgnoreCase(uri.getHost())) {
                System.out.println("Invalid GitHub URL!");
                return false;
            }

            String[] parts = uri.getPath().replaceAll("^/|/$", "").split("/");

            if (parts.length != 2 || parts[0].isBlank() || parts[1].isBlank()
                    || projectName.isBlank()) {
                System.out.println("Invalid GitHub Repository URL!");
                return false;
            }

            String owner = parts[0];
            String repoName = parts[1].replaceFirst("\\.git$", "");

            System.out.println("\nFetching GitHub Repository Details...");

            String json = new github_api().fetchRepositoryDetails(owner, repoName);

            if (json == null) {
                System.out.println("Unable to fetch repository details.");
                return false;
            }

            JsonObject data = JsonParser.parseString(json).getAsJsonObject();
            String actualName = data.get("name").getAsString();
            String language = data.get("language").isJsonNull()
                    ? "Not specified" : data.get("language").getAsString();
            String visibility = data.get("visibility").getAsString();
            String actualOwner = data.getAsJsonObject("owner").get("login").getAsString();

            repositoryinfo = new githubrepo(projectName, url, language, actualOwner, visibility);
            selectedrepo = new github_repo(actualOwner, actualName);
            return true;

        } catch (Exception e) {
            System.out.println("Repository Setup Error: " + e.getMessage());
            return false;
        }
    }

    static class StartupThread extends Thread {
        @Override
        public void run() {
            try {
                System.out.println("Repository Name: " + repositoryinfo.getRepositoryName());
                Thread.sleep(1000);
                System.out.println("Repository URL: " + repositoryinfo.getRepositoryUrl());
                Thread.sleep(1000);
                System.out.println("Main Language: " + repositoryinfo.getlanguage());
                Thread.sleep(1000);
                repositoryinfo.owner();
                Thread.sleep(1000);
                System.out.println("Repository Visibility: " + repositoryinfo.getvisibility());
                Thread.sleep(1000);
                repositoryinfo.repositorytype();
                Thread.sleep(1000);
                System.out.println("GitHub URL Valid: " + repositoryinfo.validateurl());
                Thread.sleep(1000);
                repositoryinfo.analyzerepository();
                Thread.sleep(10000);
                repositoryinfo.showanalyzerinfo();
                Thread.sleep(1000);
                repoanalyzer.showprojectname();

            } catch (InterruptedException e) {
                System.out.println("Thread Interrupted!");
            }
        }
    }

    static void analyzeFile() {
        File file = new File(ask("Enter file path: "));
        filescanner scanner = new filescanner();

        if (file.isFile() && !scanner.shouldSkipFile(file)) {
            System.out.println("\n===== SPECIFIC FILE ANALYSIS =====");
            System.out.println("File Name: " + file.getName());
            System.out.println("File Path: " + file.getAbsolutePath());
            System.out.println("File Size: " + file.length() + " bytes");
            scanner.countlines(file);
        } else {
            System.out.println("Invalid or unsupported file.");
        }
    }

    static void analyzeRepository() throws Exception {
        String path = ask("Local repository folder path: ");

        if (!new repositoryfolder(path).validfolderpath()) {
            System.out.println("Invalid repository folder!");
            return;
        }

        File root = new File(path);
        filescanner scanner = new filescanner();

        System.out.println("\n===== REPOSITORY SCANNER =====");
        scanner.scanfile(path);
        scanner.scanRecursive(root);
        scanner.groupAndSortFiles(root);
        scanner.generateReport(root);

        System.out.println("\n===== DEPENDENCY ANALYSIS =====");
        new dependencyanalizer().startanalizer();
        new importanalyzer().analyze_import_files(root);
        new classdependencichack().cl_anal(root);
        new direct_indirect_dep().ana_dep(root);
        new filedependencyanalyzer().analyze_file_dependency(root);
        new folderdependencyanalyzer().analyze_folder_dependency(root);

        System.out.println("\n===== GITHUB ISSUE FETCHING =====");
        String json = new github_api().fetchIssues(selectedrepo);
        showIssues(json);
    }

    static void githubAnalysis(boolean search, int option) throws Exception {
        String json = new github_api().fetchIssues(selectedrepo);

        if (json == null) {
            System.out.println("Unable to fetch GitHub issues.");
            return;
        }

        ArrayList<github_issue> issues = new issue_parser().parseIssues(json);

        if (search) {
            String keyword = ask("Enter issue title keyword: ").toLowerCase();
            ArrayList<github_issue> matched = new ArrayList<>();

            for (github_issue issue : issues) {
                if (issue.gettitle().toLowerCase().contains(keyword))
                    matched.add(issue);
            }

            issues = matched;
        }

        showIssues(issues, option);
    }

    static void showIssues(String json) {
        if (json == null) {
            System.out.println("No GitHub data received.");
            return;
        }

        showIssues(new issue_parser().parseIssues(json), 0);
    }

    static void showIssues(ArrayList<github_issue> issues) {
        showIssues(issues, 0);
    }

    static void showIssues(ArrayList<github_issue> issues, int option) {
        if (issues.isEmpty()) {
            System.out.println("No matching issues found.");
            return;
        }

        ArrayList<task> recommendations = new issue_rec().recommend(issues, 5, option);
        new github_issue_report().showReport(recommendations, issues);
    }
}
