package fr.rk.aoc.challenge;

import java.util.*;

public class Day1 {

    public static long getMaxPresentsCrate(List<String> crates, boolean leastOften) {
        Map<Integer, Integer> crateList = new HashMap<>();
        crates.stream().map(Integer::parseInt).forEach(v -> {
            if(crateList.containsKey(v)) {
                crateList.put(v, crateList.get(v) + 1);
            } else {
                crateList.put(v,1);
            }
        });
        List<Integer> sortedCrates = crateList.entrySet().stream().sorted(Map.Entry.comparingByValue()).map(Map.Entry::getKey).toList();
        if(!leastOften) {
            sortedCrates = sortedCrates.reversed();
        }
        return (long) sortedCrates.get(0) * sortedCrates.get(1) * sortedCrates.get(2);
    }
}
