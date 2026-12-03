package fr.rk.aoc.challenge;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Day2 {
    private static final Map<Character, Integer> instructions = new HashMap<>(
            Map.of('r', 1,
                    'o',2,
                    'y',3,
                    'g', 4,
                    'b',5,
                    'v', 6)
    );

    public static int getTotalDistance(String program) {
        char start = 'r';
        int totalDistance = 0;
        for (Character end : program.toCharArray()) {
            totalDistance += getDistance(start, end);
            start = end;
        }
        return totalDistance;
    }

    public static int distWithRework(String program) {
        Map<Character, Integer> occurences = new HashMap<>();
        program.chars().forEach(v -> occurences.merge((char) v, 1, Integer::sum));
        int totalDistance = 0;
        char current = 'r';
        while(!occurences.isEmpty()) {
            char next = getNextMaxPos(occurences, current);
            if(next == current) {
                totalDistance += 6*occurences.get(current);
                occurences.remove(current);
            } else {
                totalDistance += getDistance(current, next);
                current = next;
                occurences.put(current, occurences.get(current)-1);
                if (occurences.get(current) == 0) {
                    occurences.remove(current);
                }
            }
        }
        return totalDistance;
    }

    private static char getNextMaxPos(Map<Character, Integer> occurences, char current) {
        if(occurences.containsKey(current)) {
            return current;
        } else {
            char max = 'a';
            int maxDist = 0;
            for(Map.Entry<Character, Integer> e : occurences.entrySet()) {
                int dist = getDistance(current, e.getKey());
                if (dist > maxDist) {
                    maxDist = dist;
                    max = e.getKey();
                }
            }
            return max;
        }
    }

    private static int getDistance(char start, char end) {
        int startValue = instructions.get(start);
        int endValue = instructions.get(end);
        if(endValue < startValue) {
            return endValue + (6 - startValue);
        } else if (startValue == endValue) {
            return 6;
        } else {
            return instructions.get(end) - instructions.get(start);
        }
    }
}
