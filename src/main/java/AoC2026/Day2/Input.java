package AoC2026.Day2;

import java.util.ArrayList;
import java.util.List;

public class Input {

    private String input;

    public Input(String s) {
        input = s;
    }

    public List<Character> parseInput() {
        List<Character> res = new ArrayList<>();
        for (int i = 0; i < input.length(); i++) {
            res.add(input.charAt(i));
        }
        return res;
    }
}
