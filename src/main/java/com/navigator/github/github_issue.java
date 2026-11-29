package com.navigator.github;

import java.util.ArrayList;

public class github_issue {
    private int number;
    private String title;
    private String body;
    private String url;
    private ArrayList<String> labels;

    public github_issue(int number, String title, String body,
                        String url, ArrayList<String> labels) {
        this.number = number;
        this.title = title;
        this.body = body;
        this.url = url;
        this.labels = labels;
    }

    public int getnumber() {
        return number;
    }

    public String gettitle() {
        return title;
    }

    public String getbody() {
        return body;
    }

    public String geturl() {
        return url;
    }

    public ArrayList<String> getlabels() {
        return labels;
    }
}