package AoC2026.Day1;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Day1 {

    private List<Integer> input;

    public Day1(String s) {
        input = new Input(s).parseInput();
    }

    public long task1() {
        List<Integer> mostCommon = new ArrayList<>();
        Map<Integer, Integer> map = new HashMap<>();
        for (Integer i : input) {
            Integer i1 = map.get(i);
            map.put(i, i1 == null ? 1 : i1 + 1);
        }
        for (int i = 0; i < 3; i++) {
            Integer value = map.entrySet().stream().max(Map.Entry.comparingByValue()).get().getKey();
            mostCommon.add(value);
            map.remove(value);
        }
        return mostCommon.stream().reduce(1, (a, b) -> a * b);
    }

    public long task2() {
        List<Integer> leastCommon = new ArrayList<>();
        Map<Integer, Integer> map = new HashMap<>();
        for (Integer i : input) {
            Integer i1 = map.get(i);
            map.put(i, i1 == null ? 1 : i1 + 1);
        }
        for (int i = 0; i < 3; i++) {
            Integer value = map.entrySet().stream().min(Map.Entry.comparingByValue()).get().getKey();
            leastCommon.add(value);
            map.remove(value);
        }
        return leastCommon.stream().reduce(1, (a, b) -> a * b);
    }
}
