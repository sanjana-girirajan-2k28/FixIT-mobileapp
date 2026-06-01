package com.fixit.app.models;

import java.util.List;

public class Shortcut {
    public String groupTitle;
    public List<String[]> entries; // {keys, description}

    public Shortcut(String groupTitle, List<String[]> entries) {
        this.groupTitle = groupTitle;
        this.entries = entries;
    }
}
