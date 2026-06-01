package com.fixit.app.models;

public class Faq {
    public String question;
    public String answer;
    public boolean expanded;

    public Faq(String question, String answer) {
        this.question = question;
        this.answer = answer;
    }
}
