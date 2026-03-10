package com.example.techbot;

import java.util.List;

public class UserSession {

    private Word currentWord;
    private boolean waitingForAnswer;
    private List<String> currentOptions;

    public Word getCurrentWord() {
        return currentWord;
    }

    public void setCurrentWord(Word currentWord) {
        this.currentWord = currentWord;
    }

    public boolean isWaitingForAnswer() {
        return waitingForAnswer;
    }

    public void setWaitingForAnswer(boolean waitingForAnswer) {
        this.waitingForAnswer = waitingForAnswer;
    }

    public List<String> getCurrentOptions() {
        return currentOptions;
    }

    public void setCurrentOptions(List<String> currentOptions) {
        this.currentOptions = currentOptions;
    }

    public void clearQuizState() {
        this.currentWord = null;
        this.currentOptions = null;
        this.waitingForAnswer = false;
    }
}
