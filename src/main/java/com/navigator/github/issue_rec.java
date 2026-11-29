package com.navigator.github;

import java.util.ArrayList;
import com.navigator.planner.task;
import com.navigator.planner.taskanalyzer;
import com.navigator.planner.testsco;

public class issue_rec {

    // Option -> keywords (title/body/label e khujbe)
    private static final String[] BUG = {"bug", "fix", "error", "crash", "exception",
            "fail", "broken", "regression", "defect", "incorrect", "wrong"};
    private static final String[] FEATURE = {"feature", "enhancement", "add ", "support",
            "implement", "new ", "request", "proposal"};
    private static final String[] DOCS = {"doc", "documentation", "readme", "typo",
            "tutorial", "guide", "comment", "example", "wiki"};
    private static final String[] TEST = {"test", "testing", "coverage"};
    private static final String[] FIRST = {"good first issue", "first contribution",
            "beginner", "first-timers", "good-first-issue", "starter", "easy"};

    private boolean hasAny(String text, String[] words) {
        for (String w : words) {
            if (text.contains(w)) return true;
        }
        return false;
    }

    private boolean matches(github_issue issue, int option) {
        String title = issue.gettitle().toLowerCase();

        String[] words;
        switch (option) {
            case 1: words = BUG; break;
            case 2: words = FEATURE; break;
            case 3: words = DOCS; break;
            case 4: words = TEST; break;
            case 5: words = FIRST; break;
            default: return true; // option 0 (search / whole repo): sob issue
        }

        // Label e match hole sobcheye strong signal
        for (String label : issue.getlabels()) {
            if (hasAny(label.toLowerCase(), words)) return true;
        }

        // Title e match
        if (hasAny(title, words)) return true;

        return false;
    }

    public ArrayList<task> recommend(ArrayList<github_issue> issues, int limit, int option) {

        ArrayList<task> tasks = new ArrayList<>();
        taskanalyzer analyzer = new taskanalyzer();
        int id = 1;

        for (github_issue issue : issues) {
            if (matches(issue, option)) {
                tasks.add(analyzer.analyzeTask(id, issue.gettitle(), issue.getbody()));
                id++;
            }
        }

        testsco scorer = new testsco();
        scorer.calculateScore(tasks);

        return scorer.rec_Tasks(tasks, limit);
    }
}