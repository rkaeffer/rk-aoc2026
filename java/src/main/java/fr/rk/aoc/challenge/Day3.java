package fr.rk.aoc.challenge;

import java.util.List;

public class Day3 {

    public static int getNbSquare(List<String> input, boolean withRotation) {
        boolean[][] treeMap = parseTreeMap(input);
        int cnt = 0;
        for(int i=0; i<treeMap.length-1; i++) {
            for(int j=0; j<treeMap[i].length-1; j++) {
                //Now check possibilities
                if(treeMap[i][j]) {
                    for(int k=1; k<treeMap[i].length-Math.max(i,j); k++) {
                        if(treeMap[i][j+k] && treeMap[i+k][j] && treeMap[i+k][j+k]) {
                            cnt++;
                        }
                        if(withRotation) {
                            for(int l=1; l<(treeMap.length-i); l++) {
                                int sa = treeMap.length;
                                if(i+l<sa && j+k<sa && i+k<sa && j-l>=0 && i+k+l<sa && j+k-l>=0) {
                                    if (treeMap[i + l][j + k] && treeMap[i + k][j - l] && treeMap[i + k + l][j + k - l]) {
                                        cnt++;
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        return cnt;
    }

    private static boolean[][] parseTreeMap(List<String> input) {
        boolean[][] treeMap = new boolean[input.size()][input.get(0).length()];
        for(int i=0; i<input.size(); i++) {
            for(int j=0; j<input.get(i).length(); j++) {
                treeMap[i][j] = input.get(i).charAt(j) == '#';
            }
        }
        return treeMap;
    }
}
