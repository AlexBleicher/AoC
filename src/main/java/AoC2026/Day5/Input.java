package AoC2026.Day5;

import java.util.Arrays;
import java.util.List;

public class Input {

    private String input;

    public Input(String s) {
        input = s;
    }

    public List<String> parseInput() {
        return Arrays.stream(input.split(" ")).toList();
    }
}
