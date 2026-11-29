package com.navigator.planner;
import java.util.ArrayList;
import java.util.Comparator;
public class testsco {
     public void calculateScore(ArrayList<task> tasks) {

        for (task t:tasks) {

            int score = 0;

            // Priority অনুযায়ী Score
            if (t.getpriority().equals("High")) {
                score += 3;
            } 
            else if (t.getpriority().equals("Medium")) {
                score += 2;
            } 
            else {
                score += 1;
            }

            // Difficulty অনুযায়ী Score
            if (t.getdifficulty().equals("Easy")) {
                score += 3;
            } 
            else if (t.getdifficulty().equals("Medium")) {
                score += 2;
            } 
            else {
                score += 1;
            }

            // আনুমানিক সময় অনুযায়ী Score
            if (t.getestimatedtime().equals("1-2 hours")) {
                score += 3;
            } 
            else if (t.getestimatedtime().equals("2-4 hours")) {
                score += 2;
            } 
            else {
                score += 1;
            }

            // হিসাব করা Score Task Object-এ রাখা
            t.setscore(score);
        }
    }

    // Score অনুযায়ী সাজিয়ে নির্দিষ্ট সংখ্যক Task নেওয়া
    public ArrayList<task> rec_Tasks(ArrayList<task> tasks, int limit) {

        // বেশি Score আগে থাকবে
        tasks.sort(Comparator.comparingInt(task::getscore).reversed());

        ArrayList<task> rec = new ArrayList<>();

        for (int i = 0; i < tasks.size() && i < limit; i++) {
            rec.add(tasks.get(i));
        }

        return rec;
    }

}