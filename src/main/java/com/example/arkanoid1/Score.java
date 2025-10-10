package com.example.arkanoid1;

public class Score {
    public String playerName;
    public int round;
    public int totalScore;

    public Score(String data) {
        String[] parts = data.split(",");
        this.playerName = parts[0];
        this.round = Integer.parseInt(parts[1]);
        this.totalScore = Integer.parseInt(parts[2]);
    }

    public Score(String playerName, int round, int totalScore) {
        this.playerName = playerName;
        this.round = round;
        this.totalScore = totalScore;
    }

    public String getString() {
        return this.playerName + "," + this.round + "," + this.totalScore;
    }

    public String getDisplayString() {
        return this.playerName + " - Round: " + this.round + " - Score: " + this.totalScore;
    }
}
