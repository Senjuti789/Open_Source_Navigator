package com.navigator.github;

import java.util.ArrayList;
import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.google.gson.JsonElement;

public class issue_parser {

    public ArrayList<github_issue> parseIssues(String jsondata) {

        ArrayList<github_issue> issues = new ArrayList<>();
        Gson gson = new Gson();
        JsonArray jsonarray = gson.fromJson(jsondata, JsonArray.class);

        for (int i = 0; i < jsonarray.size(); i++) {

            JsonObject issue = jsonarray.get(i).getAsJsonObject();

            if (issue.has("pull_request")) {
                continue;
            }

            int number = issue.get("number").getAsInt();
            String title = issue.get("title").getAsString();

            String body = issue.has("body") && !issue.get("body").isJsonNull()
                    ? issue.get("body").getAsString() : "";

            String url = issue.get("html_url").getAsString();

            ArrayList<String> labels = new ArrayList<>();
            JsonArray labelArray = issue.getAsJsonArray("labels");

            if (labelArray != null) {
                for (JsonElement label : labelArray) {
                    labels.add(label.getAsJsonObject().get("name").getAsString());
                }
            }

            issues.add(new github_issue(number, title, body, url, labels));
        }

        return issues;
    }
}