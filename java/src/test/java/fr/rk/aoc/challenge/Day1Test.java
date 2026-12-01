package fr.rk.aoc.challenge;

import fr.rk.aoc.challenge.utils.FileUtils;
import lombok.extern.slf4j.Slf4j;
import org.hamcrest.MatcherAssert;
import org.hamcrest.Matchers;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Arrays;

@Slf4j
public class Day1Test {

    ArrayList<String> inputTest = new ArrayList<>(Arrays.asList(
            "57",
            "57",
            "55",
            "57",
            "76",
            "78",
            "57",
            "45",
            "43",
            "78",
            "43",
            "76",
            "43",
            "78",
            "57",
            "45",
            "57",
            "76",
            "43",
            "43",
            "76"
    ));

    @Test
    public void testMostPresentsCrate() {
        MatcherAssert.assertThat("Total is 186276", Day1.getMaxPresentsCrate(inputTest, false), Matchers.equalTo(186276L));
    }

    @Test
    public void testMostPresentsCrateLeastOften() {
        MatcherAssert.assertThat("Total is 186276", Day1.getMaxPresentsCrate(inputTest, true), Matchers.equalTo(193050L));
    }

    @Test
    public void getFirstChallengeResult() {
        FileUtils.readInputFileAsList("input.txt", 1).ifPresent(lines -> log.info("The answer of Part 1 is {}", Day1.getMaxPresentsCrate(lines, false)));
    }

    @Test
    public void getSecondChallengeResult() {
        FileUtils.readInputFileAsList("input.txt", 1).ifPresent(lines -> log.info("The answer of Part 2 is {}", Day1.getMaxPresentsCrate(lines, true)));
    }
}
