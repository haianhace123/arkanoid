package com.example.arkanoid1;

import java.util.ArrayList;
import java.util.List;

public class WallFactory {

    private static final double START_X = 8.0;
    private static final double START_Y = 50.0;
    private static final double WIDTH = 44.0;
    private static final double HEIGHT = 20.0;

    public static List<Wall> createWalls(int stage) {
        List<Wall> walls = new ArrayList<>();

        String[][] pattern = switch (stage) {
            case 1 -> new String[][]{
                    {"empty","empty","empty","empty","empty","empty","empty","empty","empty","empty","empty"},
                    {"pink","cyan","red","empty","yellow","green","blue","empty","orange","pink","cyan"},
                    {"blue","empty","empty","empty","orange","empty","pink","empty","empty","empty","red"},
                    {"green","empty","empty","empty","cyan","empty","yellow","empty","empty","empty","orange"},
                    {"yellow","empty","empty","empty","red","empty","green","empty","empty","empty","blue"},
                    {"orange","empty","empty","empty","pink","blue","cyan","empty","empty","empty","pink"},
                    {"red","empty","empty","empty","green","empty","orange","yellow","empty","empty","cyan"},
                    {"cyan","pink","yellow","empty","blue","empty","empty","red","green","empty","orange"}
            };
            case 2 -> new String[][]{
                    {"empty","empty","empty","empty","empty","empty","empty","empty","empty","empty","empty","empty"},
                    {"red","orange","empty","blue","yellow","empty","green","empty","pink","red","red","empty"},
                    {"orange","empty","red","empty","blue","pink","blue","empty","red","empty","orange","empty"},
                    {"red","empty","pink","empty","green","empty","yellow","empty","orange","empty","red","empty"},
                    {"yellow","empty","empty","empty","blue","empty","pink","empty","green","empty","red","empty"},
                    {"orange","empty","empty","empty","green","empty","blue","empty","pink","empty","yellow","empty"},
                    {"pink","empty","empty","empty","yellow","empty","green","empty","orange","empty","red","empty"},
                    {"red","empty","empty","empty","blue","empty","orange","empty","pink","red","yellow","empty"}
            };
            case 3 -> new String[][]{
                    {"empty","empty","empty","silver","silver","silver","silver","silver","silver","empty","empty","empty"},
                    {"empty","empty","silver","blue","blue","silver","silver","blue","blue","silver","empty","empty"},
                    {"empty","silver","blue","cyan","blue","blue","blue","blue","cyan","blue","silver","empty"},
                    {"silver","blue","blue","blue","silver","silver","silver","silver","blue","blue","blue","silver"},
                    {"gray","silver","silver","silver","silver","silver","silver","silver","silver","silver","silver","gray"},
                    {"empty","empty","green","green","green","green","green","green","green","green","empty","empty"},
                    {"empty","yellow","yellow","yellow","yellow","yellow","yellow","yellow","yellow","yellow","yellow","empty"},
                    {"empty","empty","empty","orange","orange","orange","orange","orange","orange","empty","empty","empty"}
            };
            case 4 -> new String[][]{
                    {"empty", "empty", "empty", "empty", "empty", "empty", "empty", "empty", "empty", "empty", "empty"},
                    {"red", "empty", "orange", "empty", "pink", "blue", "yellow", "empty", "green", "cyan", "empty"},
                    {"pink", "orange", "blue", "empty", "red", "empty", "empty", "empty", "silver", "empty", "empty"},
                    {"yellow", "empty", "green", "empty", "orange", "empty", "empty", "empty", "pink", "empty", "empty"},
                    {"cyan", "empty", "red", "empty", "yellow", "empty", "empty", "empty", "blue", "empty", "empty"},
                    {"blue", "empty", "pink", "empty", "green", "cyan", "red", "empty", "orange", "yellow", "empty"},
                    {"empty", "empty", "empty", "empty", "empty", "empty", "empty", "empty", "empty", "empty", "empty"},
                    {"empty", "empty", "empty", "empty", "empty", "empty", "empty", "empty", "empty", "empty", "empty"}
            };
            case 5 -> new String[][]{
                    {"empty","empty","empty","empty","empty","empty","empty","empty","empty","empty","empty"},
                    {"empty","empty","empty","empty","empty","empty","empty","empty","empty","empty","empty"},
                    {"empty","red","empty","orange","empty","yellow","empty","green","empty","blue","empty"},
                    {"empty","empty","orange","empty","yellow","empty","green","empty","blue","empty","empty"},
                    {"empty","pink","empty","silver","empty","black","empty","gray","empty","red","empty"},
                    {"empty","empty","silver","empty","black","empty","gray","empty","red","empty","empty"},
                    {"empty","orange","empty","yellow","empty","green","empty","blue","empty","pink","empty"},
                    {"empty","empty","yellow","empty","green","empty","blue","empty","pink","empty","empty"},
                    {"empty","red","empty","orange","empty","yellow","empty","green","empty","blue","empty"},
                    {"empty","empty","empty","empty","empty","empty","empty","empty","empty","empty","empty"},
                    {"empty","empty","empty","empty","empty","empty","empty","empty","empty","empty","empty"},
                    {"empty","empty","empty","empty","empty","empty","empty","empty","empty","empty","empty"},
                    {"empty","empty","empty","empty","empty","empty","empty","empty","empty","empty","empty"}
            };
            case 6 -> new String[][]{
                    {"empty", "empty", "empty", "empty", "empty", "empty", "empty", "empty", "empty", "empty", "empty"},
                    {"empty", "empty", "empty", "empty", "empty", "empty", "empty", "empty", "empty", "empty", "empty"},
                    {"empty", "red", "red", "red", "empty", "empty", "empty", "black", "black", "black", "empty"},
                    {"empty", "red", "empty", "empty", "empty", "empty", "empty", "empty", "empty", "black", "empty"},
                    {"empty", "red", "empty", "empty", "silver", "silver", "silver", "empty", "empty", "black", "empty"},
                    {"empty", "empty", "empty", "silver", "empty", "empty", "empty", "silver", "empty", "empty", "empty"},
                    {"empty", "pink", "empty", "empty", "silver", "silver", "silver", "empty", "empty", "orange", "empty"},
                    {"empty", "pink", "empty", "empty", "empty", "empty", "empty", "empty", "empty", "orange", "empty"},
                    {"empty", "pink", "pink", "pink", "empty", "empty", "empty", "orange", "orange", "orange", "empty"},
                    {"empty", "empty", "empty", "empty", "empty", "empty", "empty", "empty", "empty", "empty", "empty"},
                    {"empty", "empty", "empty", "empty", "empty", "empty", "empty", "empty", "empty", "empty", "empty"},
                    {"empty", "empty", "empty", "empty", "empty", "empty", "empty", "empty", "empty", "empty", "empty"},
                    {"empty", "empty", "empty", "empty", "empty", "empty", "empty", "empty", "empty", "empty", "empty"}
            };
            case 7 -> new String[][]{
                    {"empty", "empty", "empty", "empty", "empty", "empty", "empty", "empty", "empty", "empty", "empty"},
                    {"empty", "empty", "red", "empty", "red", "empty", "red", "empty", "red", "empty", "empty"},
                    {"empty", "empty", "red", "blue", "white", "green", "black", "red", "red", "empty", "empty"},
                    {"empty", "empty", "empty", "white", "orange", "orange", "white", "white", "empty", "empty", "empty"},
                    {"empty", "empty", "empty", "empty", "green", "green", "red", "empty", "empty", "empty", "empty"},
                    {"empty", "empty", "empty", "empty", "red", "black", "pink", "empty", "empty", "empty", "empty"},
                    {"empty", "empty", "empty", "empty", "yellow", "blue", "orange", "empty", "empty", "empty", "empty"},
                    {"empty", "empty", "empty", "white", "silver", "orange", "orange", "white", "empty", "empty", "empty"},
                    {"empty", "empty", "red", "red", "yellow", "blue", "green", "red", "white", "empty", "empty"},
                    {"empty", "red", "red", "yellow", "green", "pink", "black", "red", "white", "red", "empty"},
                    {"empty", "empty", "empty", "empty", "empty", "empty", "empty", "empty", "empty", "empty", "empty"},
                    {"empty", "empty", "empty", "empty", "empty", "empty", "empty", "empty", "empty", "empty", "empty"},
                    {"empty", "empty", "empty", "empty", "empty", "empty", "empty", "empty", "empty", "empty", "empty"}
            };
            default -> new String[0][0];
        };

        for (int row = 0; row < pattern.length; row++) {
            for (int col = 0; col < pattern[row].length; col++) {
                String type = pattern[row][col];
                if (!type.equals("empty")) {
                    double x = START_X + col * WIDTH;
                    double y = START_Y + row * HEIGHT;
                    walls.add(new Wall(x, y, type, stage));
                }
            }
        }

        return walls;
    }
}
