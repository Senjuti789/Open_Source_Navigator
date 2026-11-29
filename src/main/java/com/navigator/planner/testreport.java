package com.navigator.planner;
import java.util.ArrayList;
public class testreport {
    // Recommended Task-গুলোর Report দেখানো
    public void showReport(ArrayList<task> rec2) {

        System.out.println("\n======= TASK RECOMMENDATION REPORT =======");

        if (rec2.isEmpty()) {
            System.out.println("No Task Found!");
            return;
        }

        int rank = 1;

        for (task t2 : rec2) {

            System.out.println("\nRecommendation Rank: " + rank);
            System.out.println("Task ID: " + t2.getid());
            System.out.println("Title: " + t2.gettitle());
            System.out.println("Description: " + t2.getdescription());
            System.out.println("Priority: " + t2.getpriority());
            System.out.println("Difficulty: " + t2.getdifficulty());
            System.out.println("Estimated Time: " + t2.getestimatedtime());
            System.out.println("Score: " + t2.getscore());

            rank++;
        }

        System.out.println("\n======= REPORT COMPLETED =======");
    }

}
