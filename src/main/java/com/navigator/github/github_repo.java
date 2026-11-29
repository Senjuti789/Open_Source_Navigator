package com.navigator.github;

public class github_repo {
    private String owner;
    private String repo;

    
    public github_repo(String owner, String repo) {
        this.owner = owner;
        this.repo = repo;
    }
    public String getowner() {
        return owner;
    }
    public String getrepo() {
        return repo;
    }

}
