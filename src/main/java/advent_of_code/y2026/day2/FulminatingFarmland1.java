package advent_of_code.y2026.day2;


import advent_of_code.y2026.AbstractRunnable;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class FulminatingFarmland1 extends AbstractRunnable {

    public static void main(String[] args) {
        new FulminatingFarmland1().start();
    }

    @Override
    protected String source() { return "input.txt"; }

    Map<String, Integer> distances = Map.of(
            "r", 0,
            "o", 1,
            "y", 2,
            "g", 3,
            "b", 4,
            "v", 5
    );

    List<String> program;

    @Override
    protected void init() {
        program = new ArrayList<>();
        String line = readLines().findFirst().get();
        for (char c : line.toCharArray()) {
            program.add(String.valueOf(c));
        }
    }

    @Override
    protected Object run() {

        int total = 0;
        int current = 0;

        for (String color : program) {
            int next = distances.get(color);
            if (next == current) {
                total += 6;
            } else if (next > current) {
                total += next - current;
            } else {
                total += (5 - current) + next + 1;
            }
            current = next;
        }

        return total;
    }

}
