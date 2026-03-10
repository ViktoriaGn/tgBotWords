package com.example.techbot;

public class Word {

    private final String english;
    private final String russian;

    public Word(String english, String russian) {
        this.english = english;
        this.russian = russian;
    }

    public String getEnglish() {
        return english;
    }

    public String getRussian() {
        return russian;
    }

    @Override
    public String toString() {
        return english + " - " + russian;
    }
}
