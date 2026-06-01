package com.fixit.app.models;

import java.util.List;

public class Issue {
    public String id;
    public String title;
    public String description;
    public List<Solution> solutions;
    public String categoryId;

    public Issue(String id, String title, String description, List<Solution> solutions) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.solutions = solutions;
    }
}
