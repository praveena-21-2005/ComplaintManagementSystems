package com.cms.model;

public class Complaint {
	private String name;
    private String issue;

    public Complaint(String name, String issue) {
        this.name = name;
        this.issue = issue;
    }

    public String getName() {
        return name;
    }

    public String getIssue() {
        return issue;
    }

}
