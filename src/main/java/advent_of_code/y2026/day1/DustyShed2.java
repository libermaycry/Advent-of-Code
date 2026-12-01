package advent_of_code.y2026.day1;


import advent_of_code.y2026.AbstractRunnable;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.stream.Collectors;

public class DustyShed2 extends AbstractRunnable {

    public static void main(String[] args) {
        new DustyShed2().start();
    }

    @Override
    protected String source() { return "input.txt"; }

    @Override
    protected Object run() {
        Map<Integer, Integer> map = new HashMap<>();
        for(int n : readLines().map(Integer::valueOf).toList()) {
            int count = map.getOrDefault(n, 0);
            map.put(n, count + 1);
        }
        Map<Integer, Integer> sortedMap = map.entrySet()
                .stream()
                .sorted(Map.Entry.<Integer, Integer>comparingByValue().reversed())
                .collect(Collectors.toMap(
                        Map.Entry::getKey,
                        Map.Entry::getValue,
                        (e1, e2) -> e1,
                        LinkedHashMap::new
                ));
        ArrayList<Map.Entry<Integer, Integer>> sortedEntries = new ArrayList<>(sortedMap.entrySet());
        return sortedEntries.get(sortedEntries.size() - 1).getKey()
                * sortedEntries.get(sortedEntries.size() - 2).getKey()
                * sortedEntries.get(sortedEntries.size() - 3).getKey();
    }
}
