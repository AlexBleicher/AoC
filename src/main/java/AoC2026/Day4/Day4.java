package AoC2026.Day4;

import java.util.ArrayList;
import java.util.List;

public class Day4 {

    public List<String> codes;
    public String inputTask2;
    public List<Character> possibleLetters;

    public Day4(String s) {
        codes = new Input(s).parseInput();
        possibleLetters = new ArrayList<>();
        possibleLetters.add('r');
        possibleLetters.add('o');
        possibleLetters.add('y');
        possibleLetters.add('g');
        possibleLetters.add('b');
        possibleLetters.add('v');
        inputTask2 = new Input(s).parseInputTask2();
    }

    public long task1() {
        long amountOfInstructions = 0;
        for (String code : codes) {
            boolean found = false;
            String instruction = "";
            while (!found) {
                for (int i = 0; i < possibleLetters.size() && !found; i++) {
                    String testInst = instruction.concat(possibleLetters.get(i).toString());
                    boolean failed = false;
                    for (int i1 = 0; i1 < code.length(); i1++) {
                        if (code.charAt(i1) != '?' && testInst.charAt(i1 % testInst.length()) == '?') {
                            StringBuilder stringBuilder = new StringBuilder(testInst);
                            stringBuilder.setCharAt(i1 % testInst.length(), code.charAt(i1));
                            testInst = stringBuilder.toString();
                        }
                        if (code.charAt(i1) != testInst.charAt(i1 % testInst.length()) && code.charAt(i1) != '?') {
                            failed = true;
                            break;
                        }
                    }
                    if (!failed) {
                        found = true;
                    }
                }
                if (!found) {
                    instruction = instruction.concat("?");
                } else {
                    amountOfInstructions += instruction.length() + 1;
                }
            }
        }
        return amountOfInstructions;
    }

    public long task2() {
        long amountOfInstructions = 0;
        boolean found = false;
        String instruction = "";
        while (!found) {
            for (int i = 0; i < possibleLetters.size() && !found; i++) {
                String testInst = instruction.concat(possibleLetters.get(i).toString());
                boolean failed = false;
                for (int i1 = 0; i1 < inputTask2.length(); i1++) {
                    if (inputTask2.charAt(i1) != '?' && testInst.charAt(i1 % testInst.length()) == '?') {
                        StringBuilder stringBuilder = new StringBuilder(testInst);
                        stringBuilder.setCharAt(i1 % testInst.length(), inputTask2.charAt(i1));
                        testInst = stringBuilder.toString();
                    }
                    if (inputTask2.charAt(i1) != testInst.charAt(i1 % testInst.length()) && inputTask2.charAt(i1) != '?') {
                        failed = true;
                        break;
                    }
                }
                if (!failed) {
                    found = true;
                }
            }
            if (!found) {
                instruction = instruction.concat("?");
            } else {
                amountOfInstructions += instruction.length() + 1;
            }
        }
        return amountOfInstructions;
    }
}

