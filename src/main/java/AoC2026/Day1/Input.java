package AoC2026.Day1;

import java.util.ArrayList;
import java.util.List;

public class Input {

    private String input;

    public Input(String input) {
        this.input = input;
    }

    public List<Integer> parseInput() {
        String[] split = input.split("\n");
        List<Integer> res = new ArrayList<>();
        for (int i = 0; i < split.length; i++) {
            res.add(Integer.parseInt(split[i]));
        }
        return res;
    }
}
