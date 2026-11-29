
package com.navigator.app;
public interface repoanalyzer {
    static String PROJECT_NAME = "Open Source Navigator";
    void analyzerepository();
    
    default void showanalyzerinfo() {
        System.out.println("Repository analyzer is ready.");
    }  
    static void showprojectname() {
        System.out.println("Project Name: " + PROJECT_NAME);
    }
}
