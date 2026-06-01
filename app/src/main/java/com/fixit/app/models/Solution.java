package com.fixit.app.models;

import java.util.List;

public class Solution {
    public int level;
    public String title;
    public List<String> steps;

    public Solution(int level, String title, List<String> steps) {
        this.level = level;
        this.title = title;
        this.steps = steps;
    }
}
