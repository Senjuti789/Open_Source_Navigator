package com.navigator.github;

import java.util.ArrayList;

import com.navigator.planner.task;

public class github_issue_report {

    private static final int MAX_DESC = 300;

    private String shorten(String text) {
        if (text == null) return "";
        String t = text.replaceAll("\\s+", " ").trim();
        if (t.length() <= MAX_DESC) return t;
        return t.substring(0, MAX_DESC) + "...";
    }

    public void showReport(ArrayList<task> recommendations,
                           ArrayList<github_issue> issues) {

        System.out.println("\n===== GitHub Issue Recommendations =====");

        if (recommendations.isEmpty()) {
            System.out.println("\nNo matching issues found for this option.");
            System.out.println("Total Recommendations: 0");
            return;
        }

        for (task t : recommendations) {

            // Task-er title diye shongshlisto GitHub Issue khuje ber kora
            github_issue match = null;
            for (github_issue issue : issues) {
                if (issue.gettitle().equals(t.gettitle())) {
                    match = issue;
                    break;
                }
            }

            System.out.println("\nIssue: " + (match != null ? "#" + match.getnumber() : "N/A"));
            System.out.println("Title: " + t.gettitle());
            System.out.println("Description: " + shorten(t.getdescription()));
            System.out.println("Priority: " + t.getpriority());
            System.out.println("Difficulty: " + t.getdifficulty());
            System.out.println("Estimated Time: " + t.getestimatedtime());
            System.out.println("Score: " + t.getscore());

            if (match != null) {
                System.out.println("GitHub Link: " + match.geturl());
            }

            System.out.println("--------------------------------");
        }

        System.out.println("Total Recommendations: " + recommendations.size());
    }
}