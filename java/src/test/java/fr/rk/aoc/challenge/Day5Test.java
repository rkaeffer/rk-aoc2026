package fr.rk.aoc.challenge;

import fr.rk.aoc.challenge.utils.FileUtils;
import lombok.extern.slf4j.Slf4j;
import org.hamcrest.MatcherAssert;
import org.hamcrest.Matchers;
import org.junit.jupiter.api.Test;

@Slf4j
public class Day5Test {

    String inputTest = "[9] [*9] [/2] [1->9] [oct] [bksp]";

    @Test
    public void testSum() {
        MatcherAssert.assertThat("Sum is 4268", Day5.getSumOfResults(inputTest, false), Matchers.equalTo(4268));
        MatcherAssert.assertThat("Sum is 35332647", Day5.getSumOfResults(inputTest, true), Matchers.equalTo(35332647));
    }

    @Test
    public void getFirstChallengeResult() {
        FileUtils.readInputFileAsList("input.txt", 5).ifPresent(lines -> log.info("The answer of Part 1 is {}", Day5.getSumOfResults(lines.getFirst(), false)));
    }

    @Test
    public void getSecondChallengeResult() {
        FileUtils.readInputFileAsList("input.txt", 5).ifPresent(lines -> log.info("The answer of Part 2 is {}", Day5.getSumOfResults(lines.getFirst(), true)));
    }
}
