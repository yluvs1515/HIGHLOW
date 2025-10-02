package com.example.demo;

public class GameState {
    private int card;
    private int score;
    private String message;

    public GameState(int card, int score, String message) {
        this.card = card;
        this.score = score;
        this.message = message;
    }

    public int getCard() { return card; }
    public int getScore() { return score; }
    public String getMessage() { return message; }
}