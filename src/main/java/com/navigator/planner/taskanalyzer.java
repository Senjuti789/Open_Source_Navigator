package com.navigator.planner;

public class taskanalyzer {
     public task analyzeTask(int id, String title, String description) {

        String text=(title + " " + description).toLowerCase();
        // Priority নির্ধারণ
        String priority="Low";
        if(text.contains("security")||text.contains("crash")||text.contains("critical")) {
            priority="High";
        } 
        else if(text.contains("bug")||text.contains("error")||text.contains("fix")) {
            priority ="Medium";
        }
        // Difficulty ও আনুমানিক সময় নির্ধারণ
        String difficulty ="Medium";
        String estimatedTime ="2-4 hours";
        if(text.contains("documentation")|| text.contains("typo") || text.contains("simple")) {
            difficulty = "Easy";
            estimatedTime = "1-2 hours";
        } 
        else if(text.contains("refactor") ||text.contains("architecture") ||text.contains("complex")) {
            difficulty ="Hard";
            estimatedTime ="4-8 hours";
        }
        return new task(id, title, description, priority, difficulty, estimatedTime);
    }
    
}