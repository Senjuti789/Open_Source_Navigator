
package com.navigator.app;

public abstract class repository {

    private String repositoryname;
    private String repositoryurl;
    private String language;

    public repository(String repositoryname, String repositoryurl, String language) {

        this.repositoryname = repositoryname;
        this.repositoryurl = repositoryurl;
        this.language = language;
    }

    public String getRepositoryName() {
        return repositoryname;
    }

    public String getRepositoryUrl() {
        return repositoryurl;
    }

    public String getlanguage() {
        return language;
    }
    public abstract void repositorytype();
    public boolean validateurl() {

        if (repositoryurl == null || repositoryurl.isEmpty()) {
            return false;
        }

        if (repositoryurl.startsWith("https://github.com/")) {
            return true;
        }

        return false;
    }
    public void repositoryinfo() {

        System.out.println("Repository Name: " + repositoryname);
        System.out.println("Repository URL: " + repositoryurl);
        System.out.println("Main Language: " + language);
    }
}
