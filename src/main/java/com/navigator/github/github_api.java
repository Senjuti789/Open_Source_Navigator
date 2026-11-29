
package com.navigator.github;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.io.IOException;

public class github_api { // GitHub API-এর সঙ্গে যোগাযোগের জন্য Class

    // GitHubRepo Object গ্রহণ করে এবং GitHub-এর Issue Data String হিসেবে Return করে
    // Network বা Thread সংক্রান্ত সমস্যা হলে Exception বাইরে পাঠায়
   public String fetchRepositoryDetails(String owner, String repo) throws IOException, InterruptedException {

    String url = "https://api.github.com/repos/" + owner + "/" + repo;

    HttpClient client = HttpClient.newBuilder()
            .followRedirects(HttpClient.Redirect.NORMAL)
            .build();

    HttpRequest.Builder builder = HttpRequest.newBuilder()
            .uri(URI.create(url))
            .header("Accept", "application/vnd.github+json")
            .header("User-Agent", "Open-Source-Navigator")
            .header("X-GitHub-Api-Version", "2022-11-28");

    String token = System.getenv("GITHUB_TOKEN");

    if (token != null && !token.isBlank()) {
        builder.header("Authorization", "Bearer " + token);
    }

    HttpRequest request = builder.GET().build();

    HttpResponse<String> response = client.send(
            request, HttpResponse.BodyHandlers.ofString());

    if (response.statusCode() == 200) {
        return response.body();
    }

    System.out.println("Repository API Error: " + response.statusCode());
    System.out.println("Error Details: " + response.body());

    return null;
}
public String fetchIssues(github_repo repo) throws IOException, InterruptedException {

    String url = "https://api.github.com/repos/" + repo.getowner() + "/" + repo.getrepo() + "/issues?state=open&per_page=100";

    HttpClient client = HttpClient.newBuilder()
            .followRedirects(HttpClient.Redirect.NORMAL)
            .build();

    HttpRequest.Builder builder = HttpRequest.newBuilder()
            .uri(URI.create(url))
            .header("Accept", "application/vnd.github+json")
            .header("User-Agent", "Open-Source-Navigator")
            .header("X-GitHub-Api-Version", "2022-11-28");

    String token = System.getenv("GITHUB_TOKEN");

    if (token != null && !token.isBlank()) {
        builder.header("Authorization", "Bearer " + token);
    }

    HttpRequest request = builder.GET().build();
    HttpResponse<String> response = client.send(
            request, HttpResponse.BodyHandlers.ofString());

    if (response.statusCode() == 200) {
        System.out.println("GitHub API Connection Successful!");
        return response.body();
    }

    System.out.println("API Error: " + response.statusCode());
    System.out.println("Error Details: " + response.body());
    return null;
}
}
