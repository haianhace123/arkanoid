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
                    {"empty","empty","empty","empty","empty","empty","empty","empty","empty","empty","empty"},
                    {"empty","empty","empty","empty","empty","empty","empty","empty","empty","empty","empty"},
                    {"empty","empty","red","orange","yellow","green","blue","pink","silver","empty","empty"},
                    {"empty","empty","orange","yellow","green","blue","pink","silver","black","empty","empty"},
                    {"empty","empty","yellow","green","blue","pink","silver","black","gray","empty","empty"},
                    {"empty","empty","green","blue","pink","silver","black","gray","red","empty","empty"},
                    {"empty","empty","blue","pink","silver","black","gray","red","orange","empty","empty"},
                    {"empty","empty","empty","empty","empty","empty","empty","empty","empty","empty","empty"},
                    {"empty","empty","empty","empty","empty","empty","empty","empty","empty","empty","empty"},
                    {"empty","empty","empty","empty","empty","empty","empty","empty","empty","empty","empty"},
                    {"empty","empty","empty","empty","empty","empty","empty","empty","empty","empty","empty"},
                    {"empty","empty","empty","empty","empty","empty","empty","empty","empty","empty","empty"}
            };
            case 2 -> new String[][]{
                    {"empty","empty","empty","empty","empty","empty","empty","empty","empty","empty","empty"},
                    {"empty","empty","empty","empty","empty","empty","empty","empty","empty","empty","empty"},
                    {"empty","empty","red","blue","green","yellow","orange","pink","silver","empty","empty"},
                    {"empty","empty","blue","green","yellow","orange","pink","silver","black","empty","empty"},
                    {"empty","empty","green","yellow","orange","pink","silver","black","gray","empty","empty"},
                    {"empty","empty","yellow","orange","pink","silver","black","gray","red","empty","empty"},
                    {"empty","empty","orange","pink","silver","black","gray","red","blue","empty","empty"},
                    {"empty","empty","pink","silver","black","gray","red","blue","green","empty","empty"},
                    {"empty","empty","empty","empty","empty","empty","empty","empty","empty","empty","empty"},
                    {"empty","empty","empty","empty","empty","empty","empty","empty","empty","empty","empty"},
                    {"empty","empty","empty","empty","empty","empty","empty","empty","empty","empty","empty"},
                    {"empty","empty","empty","empty","empty","empty","empty","empty","empty","empty","empty"},
                    {"empty","empty","empty","empty","empty","empty","empty","empty","empty","empty","empty"}
            };
            case 3 -> new String[][]{
                    {"empty","empty","empty","empty","empty","empty","empty","empty","empty","empty","empty"},
                    {"empty","empty","empty","empty","empty","empty","empty","empty","empty","empty","empty"},
                    {"empty","red","red","empty","empty","empty","empty","empty","silver","silver","empty"},
                    {"empty","red","red","empty","empty","empty","empty","empty","silver","silver","empty"},
                    {"empty","empty","empty","orange","orange","empty","pink","pink","empty","empty","empty"},
                    {"empty","empty","empty","orange","orange","empty","pink","pink","empty","empty","empty"},
                    {"empty","blue","blue","empty","empty","empty","empty","empty","black","black","empty"},
                    {"empty","blue","blue","empty","empty","empty","empty","empty","black","black","empty"},
                    {"empty","green","green","empty","empty","empty","empty","empty","gray","gray","empty"},
                    {"empty","green","green","empty","empty","empty","empty","empty","gray","gray","empty"},
                    {"empty","empty","empty","empty","empty","empty","empty","empty","empty","empty","empty"},
                    {"empty","empty","empty","empty","empty","empty","empty","empty","empty","empty","empty"},
                    {"empty","empty","empty","empty","empty","empty","empty","empty","empty","empty","empty"}
            };
            case 4 -> new String[][]{
                    {"empty","empty","empty","empty","empty","empty","empty","empty","empty","empty","empty"},
                    {"empty","empty","empty","empty","empty","empty","empty","empty","empty","empty","empty"},
                    {"empty","red","orange","yellow","green","blue","pink","silver","black","gray","empty"},
                    {"empty","orange","yellow","green","blue","pink","silver","black","gray","red","empty"},
                    {"empty","yellow","green","blue","pink","silver","black","gray","red","orange","empty"},
                    {"empty","green","blue","pink","silver","black","gray","red","orange","yellow","empty"},
                    {"empty","blue","pink","silver","black","gray","red","orange","yellow","green","empty"},
                    {"empty","pink","silver","black","gray","red","orange","yellow","green","blue","empty"},
                    {"empty","silver","black","gray","red","orange","yellow","green","blue","pink","empty"},
                    {"empty","empty","empty","empty","empty","empty","empty","empty","empty","empty","empty"},
                    {"empty","empty","empty","empty","empty","empty","empty","empty","empty","empty","empty"},
                    {"empty","empty","empty","empty","empty","empty","empty","empty","empty","empty","empty"},
                    {"empty","empty","empty","empty","empty","empty","empty","empty","empty","empty","empty"}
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
                    {"empty","empty","empty","empty","empty","empty","empty","empty","empty","empty","empty"},
                    {"empty","empty","empty","empty","empty","empty","empty","empty","empty","empty","empty"},
                    {"empty","red","red","red","empty","empty","empty","black","black","black","empty"},
                    {"empty","red","empty","empty","empty","empty","empty","empty","empty","black","empty"},
                    {"empty","red","empty","empty","silver","silver","silver","empty","empty","black","empty"},
                    {"empty","empty","empty","silver","empty","empty","empty","silver","empty","empty","empty"},
                    {"empty","pink","empty","empty","silver","silver","silver","empty","empty","orange","empty"},
                    {"empty","pink","empty","empty","empty","empty","empty","empty","empty","orange","empty"},
                    {"empty","pink","pink","pink","empty","empty","empty","orange","orange","orange","empty"},
                    {"empty","empty","empty","empty","empty","empty","empty","empty","empty","empty","empty"},
                    {"empty","empty","empty","empty","empty","empty","empty","empty","empty","empty","empty"},
                    {"empty","empty","empty","empty","empty","empty","empty","empty","empty","empty","empty"},
                    {"empty","empty","empty","empty","empty","empty","empty","empty","empty","empty","empty"}
            };
            case 7 -> new String[][]{
                    {"empty","empty","empty","empty","empty","empty","empty","empty","empty","empty","empty"},
                    {"empty","empty","empty","empty","empty","empty","empty","empty","empty","empty","empty"},
                    {"empty","red","orange","yellow","green","blue","pink","silver","black","gray","empty"},
                    {"empty","orange","yellow","green","blue","pink","silver","black","gray","red","empty"},
                    {"empty","yellow","green","blue","pink","silver","black","gray","red","orange","empty"},
                    {"empty","green","blue","pink","silver","black","gray","red","orange","yellow","empty"},
                    {"empty","blue","pink","silver","black","gray","red","orange","yellow","green","empty"},
                    {"empty","pink","silver","black","gray","red","orange","yellow","green","blue","empty"},
                    {"empty","silver","black","gray","red","orange","yellow","green","blue","pink","empty"},
                    {"empty","black","gray","red","orange","yellow","green","blue","pink","silver","empty"},
                    {"empty","empty","empty","empty","empty","empty","empty","empty","empty","empty","empty"},
                    {"empty","empty","empty","empty","empty","empty","empty","empty","empty","empty","empty"},
                    {"empty","empty","empty","empty","empty","empty","empty","empty","empty","empty","empty"}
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
