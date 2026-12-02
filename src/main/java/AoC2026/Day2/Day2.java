package AoC2026.Day2;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Day2 {

    private Map<Character, Integer> colourToIndex = new HashMap<>();
    private List<Character> instructions;

    public Day2(String s) {
        instructions = new Input(s).parseInput();
        colourToIndex.put('r', 0);
        colourToIndex.put('o', 1);
        colourToIndex.put('y', 2);
        colourToIndex.put('g', 3);
        colourToIndex.put('b', 4);
        colourToIndex.put('v', 5);
    }

    public long task1() {
        char currentPos = 'r';
        char nextPos;
        long distanceTravelled = 0;
        for (int i = 0; i < instructions.size(); i++) {
            nextPos = instructions.get(i);
            long distanceBetween;
            if (nextPos != currentPos) {
                distanceBetween = (colourToIndex.get(nextPos) - colourToIndex.get(currentPos)) % 6;
                if (distanceBetween < 0) {
                    distanceBetween += 6;
                }
            } else {
                distanceBetween = 6;
            }
            currentPos = instructions.get(i);
            distanceTravelled += distanceBetween;
        }
        return distanceTravelled;
    }

    public long task2() {
        List<Character> rearangedInstructions = new ArrayList<>();
        char currentPos = 'r';
        char furthestPossible;
        String instr = "roygbv";
        int size = instructions.size();
        while (rearangedInstructions.size() < size) {
            boolean found = false;
            for (int i = 0; i < instr.length() && !found; i++) {
                int nextInd = instr.indexOf(currentPos) - i;
                if (nextInd < 0) {
                    nextInd += 6;
                }
                char n = instr.charAt(nextInd);
                if (instructions.contains(n)) {
                    currentPos = n;
                    rearangedInstructions.add(n);
                    found = true;
                    instructions.remove(Character.valueOf(n));
                }
            }

        }
        instructions = rearangedInstructions;
        long l = task1();
        return l;
    }
}
