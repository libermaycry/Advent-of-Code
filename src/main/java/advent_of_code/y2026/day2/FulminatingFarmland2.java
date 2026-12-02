package advent_of_code.y2026.day2;


import advent_of_code.y2026.AbstractRunnable;

import java.util.HashMap;
import java.util.Map;

public class FulminatingFarmland2 extends AbstractRunnable {

    public static void main(String[] args) {
        new FulminatingFarmland2().start();
    }

    @Override
    protected String source() { return "input.txt"; }

    Map<String, Integer> colorToDist = Map.of(
            "r", 0,
            "o", 1,
            "y", 2,
            "g", 3,
            "b", 4,
            "v", 5
    );
    Map<Integer, String> distToColor = new HashMap<>();
    Map<String, Integer> left = new HashMap<>();

    @Override
    protected void init() {
        colorToDist.forEach((k,v) -> distToColor.put(v,k));
        for (char c : readLines().findFirst().get().toCharArray()) {
            String color = String.valueOf(c);
            left.put(color, left.getOrDefault(color, 0) + 1);
        }
    }

    @Override
    protected Object run() {

        int total = 0;
        int current = 0;

        while (!left.isEmpty()) {
            String color = getFurthest(distToColor.get(current));
            int next = colorToDist.get(color);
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

    private String getFurthest(String currentColor) {
        if (left.getOrDefault(currentColor, 0) > 0) {
            decreaseLeft(currentColor);
            return currentColor;
        }
        int cursor = colorToDist.get(currentColor) - 1;
        while (cursor != colorToDist.get(currentColor)) {
            if (cursor < 0) cursor = 5;
            String cursorColor = distToColor.get(cursor);
            if (left.getOrDefault(cursorColor, 0) > 0) {
                decreaseLeft(cursorColor);
                return cursorColor;
            }
            cursor--;
        }
        throw new IllegalStateException();
    }

    private void decreaseLeft(String color) {
        left.put(color, left.get(color) - 1);
        if (left.get(color) == 0) left.remove(color);
    }
}
