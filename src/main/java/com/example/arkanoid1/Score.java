package com.example.arkanoid1;

import java.text.SimpleDateFormat;
import java.util.Date;

public class Score {
    public int totalScore;
    public String date;

    public Score(String data) {
        try {
            String[] parts = data.split(",");
            if (parts.length >= 2) {
                this.totalScore = Integer.parseInt(parts[0]);
                this.date = parts.length > 1 ? parts[1] : getCurrentDate();
            } else {
                this.totalScore = Integer.parseInt(data);
                this.date = getCurrentDate();
            }
        } catch (NumberFormatException e) {
            this.totalScore = 0;
            this.date = getCurrentDate();
        }
    }

    public Score(int totalScore) {
        this.totalScore = totalScore;
        this.date = getCurrentDate();
    }

    public Score(int totalScore, String date) {
        this.totalScore = totalScore;
        this.date = date;
    }

    public String getString() {
        return this.totalScore + "," + this.date;
    }

    public String getDisplayString() {
        return "Score: " + this.totalScore;
    }

    private String getCurrentDate() {
        SimpleDateFormat sdf = new SimpleDateFormat("dd MMM");
        return sdf.format(new Date());
    }

    public String getFormattedDate() {
        return date;
    }
}