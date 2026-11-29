package com.navigator.app;

public class githubrepo extends repository implements repoanalyzer {

    static {
        System.out.println("Open Source Navigator Class Loaded.........");
    }

    private String owner;
    private String visibility;

    public githubrepo(String repositoryname, String repositoryurl,
                      String language, String owner, String visibility) {

        super(repositoryname, repositoryurl, language);
        this.owner = owner;
        this.visibility = visibility;
    }

    @Override
    public void repositoryinfo() {
        System.out.println("GitHub Repository Details:");
        System.out.println("-----------------------------");
        super.repositoryinfo();
        System.out.println("Repository Owner: " + owner);
        System.out.println("Repository Visibility: " + visibility);
        System.out.println("Repository Type: GitHub");
    }

    @Override
    public void repositorytype() {
        System.out.println("Repository Type: GitHub");
    }

    @Override
    public void analyzerepository() {
        System.out.println("Analyzing GitHub Repository...");
    }

    @Override
    public void showanalyzerinfo() {
        System.out.println("Open Source Navigator Analyzer is Ready.");
    }

    public void owner() {
        System.out.println("Repository Owner: " + owner);
    }
    public String getvisibility() {
    return visibility;
}
}