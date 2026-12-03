package AoC2026.Day3;

public class Input {

    private String input;

    public Input(String s) {
        input = s;
    }

    public char[][] parseInput() {
        String[] split = input.split("\n");
        char[][] res = new char[split.length][split[0].length()];
        for (int i = 0; i < split.length; i++) {
            String s = split[i];
            for (int i1 = 0; i1 < s.length(); i1++) {
                res[i][i1] = s.charAt(i1);
            }
        }
        return res;
    }
}
