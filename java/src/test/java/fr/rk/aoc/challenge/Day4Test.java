package fr.rk.aoc.challenge;

import fr.rk.aoc.challenge.utils.FileUtils;
import lombok.extern.slf4j.Slf4j;
import org.hamcrest.MatcherAssert;
import org.hamcrest.Matchers;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Arrays;

@Slf4j
public class Day4Test {

    ArrayList<String> inputTest = new ArrayList<>(Arrays.asList(
            "rgbrgbrgbr",
            "?rv",
            "o??v???y",
            "??bg?v??",
            "??b?????",
            "???"));

    ArrayList<String> inputTest2 = new ArrayList<>(Arrays.asList(
     "rro??",
            "?g",
            "?g???",
            "??r?????",
            "??g?",
            "??",
            "yy?v?o",
            "???v",
            "b?g??",
            "?y??v?or",
            "????r?o",
            "??",
            "?????",
            "?r??v?r"));

    @Test
    public void testSumInstr() {
        MatcherAssert.assertThat("Sum is 6", Day4.getSumOfMinInstr(inputTest, true), Matchers.equalTo(16));
        MatcherAssert.assertThat("Sum is 6", Day4.getSumOfMinInstr(inputTest2, false), Matchers.equalTo(16));
    }

    @Test
    public void getFirstChallengeResult() {
        FileUtils.readInputFileAsList("input.txt", 4).ifPresent(lines -> log.info("The answer of Part 1 is {}", Day4.getSumOfMinInstr(lines, true)));
    }

    @Test
    public void getSecondChallengeResult() {
        FileUtils.readInputFileAsList("input.txt", 4).ifPresent(lines -> log.info("The answer of Part 2 is {}", Day4.getSumOfMinInstr(lines, false)));
    }
}
