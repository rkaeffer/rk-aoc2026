package fr.rk.aoc.challenge;

import fr.rk.aoc.challenge.utils.FileUtils;
import lombok.extern.slf4j.Slf4j;
import org.hamcrest.MatcherAssert;
import org.hamcrest.Matchers;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Arrays;

@Slf4j
public class Day2Test {

    @Test
    public void testRobotDistance() {
        MatcherAssert.assertThat("Distance is 16", Day2.getTotalDistance("obbvb"), Matchers.equalTo(16));
        MatcherAssert.assertThat("Distance is 11", Day2.getTotalDistance("roygbv"), Matchers.equalTo(11));
        MatcherAssert.assertThat("Distance is 30", Day2.getTotalDistance("vbgyor"), Matchers.equalTo(30));
        MatcherAssert.assertThat("Distance is 35", Day2.getTotalDistance("vvvvvv"), Matchers.equalTo(35));
    }

    @Test
    public void testRobotDistanceRearrange() {
        MatcherAssert.assertThat("Distance is 32", Day2.distWithRework("rybryb"), Matchers.equalTo(32));
        MatcherAssert.assertThat("Distance is 33", Day2.distWithRework("vrvbvg"), Matchers.equalTo(33));
        MatcherAssert.assertThat("Distance is 55", Day2.distWithRework("groovyyoyo"), Matchers.equalTo(55));
        MatcherAssert.assertThat("Distance is 103", Day2.distWithRework("roygbvroygbvroygbv"), Matchers.equalTo(103));
    }

    @Test
    public void getFirstChallengeResult() {
        FileUtils.readInputFileAsList("input.txt", 2).ifPresent(lines -> log.info("The answer of Part 1 is {}", Day2.getTotalDistance(lines.get(0))));
    }

    @Test
    public void getSecondChallengeResult() {
        FileUtils.readInputFileAsList("input.txt", 2).ifPresent(lines -> log.info("The answer of Part 2 is {}", Day2.distWithRework(lines.get(0))));
    }


}
