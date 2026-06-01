package com.fixit.app.models;

import java.util.List;

public class Category {
    public String id;
    public String title;
    public String description;
    public int iconRes;
    public int color;
    public List<Issue> issues;

    public Category(String id, String title, String description, int iconRes, int color, List<Issue> issues) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.iconRes = iconRes;
        this.color = color;
        this.issues = issues;
        for (Issue i : issues) i.categoryId = id;
    }
}
