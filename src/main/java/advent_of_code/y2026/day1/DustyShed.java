package advent_of_code.y2026.day1;


import advent_of_code.y2026.AbstractRunnable;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.stream.Collectors;

public abstract class DustyShed extends AbstractRunnable {

    @Override
    protected String source() { return "input.txt"; }

    protected abstract int part();

    @Override
    protected Object run() {
        Map<Integer, Integer> map = new HashMap<>();
        for(int n : readLines().map(Integer::valueOf).toList()) {
            int count = map.getOrDefault(n, 0);
            map.put(n, count + 1);
        }
        Map<Integer, Integer> sortedMap = map.entrySet()
                .stream()
                .sorted(part() == 1
                        ? Map.Entry.<Integer, Integer>comparingByValue().reversed()
                        : Map.Entry.comparingByValue())
                .collect(Collectors.toMap(
                        Map.Entry::getKey,
                        Map.Entry::getValue,
                        (e1, e2) -> e1,
                        LinkedHashMap::new
                ));
        ArrayList<Map.Entry<Integer, Integer>> sortedEntries = new ArrayList<>(sortedMap.entrySet());
        return sortedEntries.get(0).getKey() * sortedEntries.get(1).getKey() * sortedEntries.get(2).getKey();
    }
}
