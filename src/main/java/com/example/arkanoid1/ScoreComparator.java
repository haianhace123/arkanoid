package com.example.arkanoid1;

import java.util.Comparator;

public class ScoreComparator implements Comparator<Score> {
    public int compare(Score s1, Score s2) {
        return Integer.compare(s2.totalScore, s1.totalScore);
    }
}
