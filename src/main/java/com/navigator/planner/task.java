
package com.navigator.planner;

public class task {
    private int id;
    private String title;
    private String description;
    private String priority;
    private String difficulty;
    private String estimatedtime;
    private int score;
    public task(int id, String title, String description,String priority, String difficulty, String estimatedtime) {
        this.id=id;
        this.title= title;
        this.description= description;
        this.priority =priority;
        this.difficulty= difficulty;
        this.estimatedtime =estimatedtime;
    }
    public int getscore() {
        return score;
    }

    public void setscore(int score) {
        this.score = score;
    }

    public int getid(){ 
        return id; 
    }
    public String gettitle(){
         return title; 
    }
    public String getdescription(){ 
        return description; 
    }
    public String getpriority(){ 
        return priority; 
    }
    public String getdifficulty() {
         return difficulty; 
    }
    public String getestimatedtime() {
         return estimatedtime; 
    }
}
