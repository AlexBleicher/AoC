package AoC2026.Day5;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Day5 {

    private List<String> commands;

    public Day5(String s) {
        commands = new Input(s).parseInput();
    }

    public long task1() {
        Set<Long> possibleNumbers = new HashSet<>();
        possibleNumbers.add(0L);
        Set<Long> currentSetOfPreviousNumbers = new HashSet<>();
        currentSetOfPreviousNumbers.add(0L);
        for (int i = 0; i < 3; i++) {
            Set<Long> nextSetOfPreviousNumbers = new HashSet<>();
            for (Long currentSetOfPreviousNumber : currentSetOfPreviousNumbers) {
                for (String command : commands) {
                    long l = changeValue(command, currentSetOfPreviousNumber);
                    nextSetOfPreviousNumbers.add(l);
                    possibleNumbers.add(l);
                }
            }
            currentSetOfPreviousNumbers = nextSetOfPreviousNumbers;
        }
        return possibleNumbers.stream().mapToLong(Long::longValue).sum();
    }

    public long task2() {
        Set<Long> possibleNumbers = new HashSet<>();
        possibleNumbers.add(0L);
        Set<Long> currentSetOfPreviousNumbers = new HashSet<>();
        currentSetOfPreviousNumbers.add(0L);
        while (currentSetOfPreviousNumbers.size() > 0) {
            Set<Long> nextSetOfPreviousNumbers = new HashSet<>();
            for (Long currentSetOfPreviousNumber : currentSetOfPreviousNumbers) {
                for (String command : commands) {
                    long l = changeValue(command, currentSetOfPreviousNumber);
                    if (Long.valueOf(l).toString().length() <= 4 && !possibleNumbers.contains(l)) {
                        nextSetOfPreviousNumbers.add(l);
                        possibleNumbers.add(l);
                    }
                }
            }
            currentSetOfPreviousNumbers = nextSetOfPreviousNumbers;
        }
        return possibleNumbers.stream().mapToLong(Long::longValue).sum();
    }


    private long changeValue(String c, long currentValue) {
        String substring = c.substring(1, c.length() - 1);
        if (substring.equals("oct")) {
            return Long.parseLong(Long.toOctalString(currentValue));
        }
        if (substring.equals("bksp")) {
            String s = "" + currentValue;
            String substring1 = s.substring(0, s.length() - 1);
            if (substring1.isEmpty()) {
                substring1 = "0";
            }
            return Long.parseLong(substring1);
        }
        if (substring.contains("->")) {
            String[] split = substring.split("->");
            String s = "" + currentValue;
            String s1 = s.replaceAll("" + split[0], "" + split[1]);
            return Long.parseLong(s1);
        }
        if (substring.contains("/")) {
            String substring1 = substring.substring((1));
            currentValue /= Long.parseLong(substring1);
            return currentValue;
        }
        if (substring.contains("*")) {
            String substring1 = substring.substring(1);
            currentValue *= Long.parseLong(substring1);
            return currentValue;
        }
        return Long.parseLong(Long.toString(currentValue).concat(substring));
    }
}
