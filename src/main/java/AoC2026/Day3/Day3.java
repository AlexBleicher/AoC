package AoC2026.Day3;

import java.util.ArrayList;
import java.util.List;

public class Day3 {

    private char[][] map;

    public Day3(String s) {
        map = new Input(s).parseInput();
    }

    public long task1() {
        long amountOfSquares = 0;
        for (int y = 0; y < map.length; y++) {
            char[] line = map[y];
            for (int x = 0; x < line.length; x++) {
                if (map[y][x] == '#') {
                    List<Integer> distXs = new ArrayList<>();
                    List<Integer> distYs = new ArrayList<>();
                    for (int x1 = x + 1; x1 < line.length; x1++) {
                        if (map[y][x1] == '#') {
                            distXs.add(x1 - x);
                        }
                    }
                    for (int y1 = y + 1; y1 < map.length; y1++) {
                        if (map[y1][x] == '#') {
                            distYs.add(y1 - y);
                        }
                    }
                    for (Integer distX : distXs) {
                        for (Integer distY : distYs) {
                            if (map[y + distY][x + distX] == '#' && map[y + distY][x] == '#' && map[y][x + distX] == '#' && distY == distX) {
                                amountOfSquares++;
                            }
                        }
                    }
                }
            }
        }
        return amountOfSquares;
    }
}
