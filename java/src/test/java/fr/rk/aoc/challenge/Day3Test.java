package fr.rk.aoc.challenge;

import fr.rk.aoc.challenge.utils.FileUtils;
import lombok.extern.slf4j.Slf4j;
import org.hamcrest.MatcherAssert;
import org.hamcrest.Matchers;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Arrays;

@Slf4j
public class Day3Test {

    ArrayList<String> inputTest11 = new ArrayList<>(Arrays.asList(
            "#...#",
            ".....",
            ".....",
            ".....",
            "#...#"));

    ArrayList<String> inputTest12 = new ArrayList<>(Arrays.asList(
            ".#..#",
            ".....",
            ".....",
            ".#..#",
            "....."));

    ArrayList<String> inputTest13 = new ArrayList<>(Arrays.asList(
            ".....",
            ".....",
            ".##..",
            ".##..",
            "....."));

    ArrayList<String> inputTest14 = new ArrayList<>(Arrays.asList(
            "#.###",
            ".##.#",
            "##.##",
            ".#.#.",
            ".##.#"));

    ArrayList<String> inputTest21 = new ArrayList<>(Arrays.asList(
        "#..#",
        ".##.",
        ".##.",
        "#..#"));

    ArrayList<String> inputTest22 = new ArrayList<>(Arrays.asList(
        "#...#",
        ".....",
        "..#.#",
        ".....",
        "#.#.#"));

    ArrayList<String> inputTest23 = new ArrayList<>(Arrays.asList(
        "#...#..",
        ".......",
        "..#...#",
        ".......",
        "#...#..",
        ".......",
        "..#...#"));

    ArrayList<String> inputTest24 = new ArrayList<>(Arrays.asList(
        ".##..",
        ".##.#",
        ".....",
        "#.##.",
        "..##."));

    ArrayList<String> inputTest31 = new ArrayList<>(Arrays.asList(
        "#.#.#",
        ".....",
        "#.#.#",
        ".....",
        "#.#.#"));

    ArrayList<String> inputTest41 = new ArrayList<>(Arrays.asList(
        "#####",
        "#####",
        "#####",
        "#####",
        "#####"));

    ArrayList<String> inputTest15 = new ArrayList<>(Arrays.asList(

            ".#...",
        "....#",
        ".....",
        "#....",
        "...#."));

    ArrayList<String> inputTest16 = new ArrayList<>(Arrays.asList(

            "..#..",
        ".....",
        "#...#",
        ".....",
        "..#.."));

    ArrayList<String> inputTest17 = new ArrayList<>(Arrays.asList(
        "....#..",
        ".......",
        "#......",
        ".......",
        "......#",
        ".......",
        "..#...."));

    ArrayList<String> inputTest32 = new ArrayList<>(Arrays.asList(

            "..#....",
            "....#..",
            ".#....#",
            "...#...",
            "#....#.",
            "..#....",
            "....#.."));

    ArrayList<String> inputTest71 = new ArrayList<>(Arrays.asList(
            "#######",
            "#######",
            "#######",
            "#######",
            "#######",
            "#######",
            "#######"));


    @Test
    public void testNbSquare() {
        MatcherAssert.assertThat("Nbsquare is 1", Day3.getNbSquare(inputTest11,false), Matchers.equalTo(1));
        MatcherAssert.assertThat("Nbsquare is 1", Day3.getNbSquare(inputTest12,false), Matchers.equalTo(1));
        MatcherAssert.assertThat("Nbsquare is 1", Day3.getNbSquare(inputTest13,false), Matchers.equalTo(1));
        MatcherAssert.assertThat("Nbsquare is 1", Day3.getNbSquare(inputTest14,false), Matchers.equalTo(1));

        MatcherAssert.assertThat("Nbsquare is 2", Day3.getNbSquare(inputTest21,false), Matchers.equalTo(2));
        MatcherAssert.assertThat("Nbsquare is 2", Day3.getNbSquare(inputTest22,false), Matchers.equalTo(2));
        MatcherAssert.assertThat("Nbsquare is 2", Day3.getNbSquare(inputTest23,false), Matchers.equalTo(2));
        MatcherAssert.assertThat("Nbsquare is 2", Day3.getNbSquare(inputTest24,false), Matchers.equalTo(2));

        MatcherAssert.assertThat("Nbsquare is 5", Day3.getNbSquare(inputTest31,false), Matchers.equalTo(5));

        MatcherAssert.assertThat("Nbsquare is 30", Day3.getNbSquare(inputTest41,false), Matchers.equalTo(30));

        MatcherAssert.assertThat("Nbsquare is 1", Day3.getNbSquare(inputTest11,true), Matchers.equalTo(1));
        MatcherAssert.assertThat("Nbsquare is 1", Day3.getNbSquare(inputTest15,true), Matchers.equalTo(1));
        MatcherAssert.assertThat("Nbsquare is 1", Day3.getNbSquare(inputTest16,true), Matchers.equalTo(1));
        MatcherAssert.assertThat("Nbsquare is 1", Day3.getNbSquare(inputTest17,true), Matchers.equalTo(1));

        MatcherAssert.assertThat("Nbsquare is 6", Day3.getNbSquare(inputTest31,true), Matchers.equalTo(6));
        MatcherAssert.assertThat("Nbsquare is 6", Day3.getNbSquare(inputTest32,true), Matchers.equalTo(6));

        MatcherAssert.assertThat("Nbsquare is 5", Day3.getNbSquare(inputTest14,true), Matchers.equalTo(5));

        MatcherAssert.assertThat("Nbsquare is 30", Day3.getNbSquare(inputTest71,true), Matchers.equalTo(196));
    }

    @Test
    public void getFirstChallengeResult() {
        FileUtils.readInputFileAsList("input.txt", 3).ifPresent(lines -> log.info("The answer of Part 1 is {}", Day3.getNbSquare(lines, false)));
    }

    @Test
    public void geSecondChallengeResult() {
        FileUtils.readInputFileAsList("input.txt", 3).ifPresent(lines -> log.info("The answer of Part 2 is {}", Day3.getNbSquare(lines, true)));
    }


}
