package fr.rk.aoc.challenge;

import java.util.Arrays;
import java.util.List;

public class Day4 {

    public static int getSumOfMinInstr(List<String> input, boolean breakLines) {
        if(breakLines) {
            return input.stream().mapToInt(Day4::getMinInstr).sum();
        } else {
            return getMinInstr(String.join("", input));
        }
    }

    private static int getMinInstr(String barcode) {
        int n = barcode.length();
        for(int i=1; i<=n; i++) {
            char[] periode = initbarcode(n);
            boolean valid = true;
            for(int j=0; j<n; j++) {
                char color = barcode.charAt(j);
                if(color == '?') {
                    continue;
                }
                int mod = j%i;
                if(periode[mod] == '?') {
                    periode[mod] = color;
                } else if(periode[mod] != color) {
                    valid=false;
                    break;
                }
            }
            if(valid) {
                return i;
            }
        }
        return -1;
    }

    private static char[] initbarcode(int length) {
        char[] chars = new char[length];
        Arrays.fill(chars, '?');
        return chars;
    }
}
