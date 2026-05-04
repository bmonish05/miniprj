package model;

public class Result {
    private String username; // Fixed: field was missing
    private int correct;
    private int incorrect;

    public Result(String username, int correct, int incorrect) {
        this.username = username; // Fixed: was never stored
        this.correct = correct;
        this.incorrect = incorrect;
    }

    public String getUsername() { return username; }
    public int getCorrect() { return correct; }
    public int getIncorrect() { return incorrect; }
}