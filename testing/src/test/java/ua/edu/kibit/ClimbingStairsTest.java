package ua.edu.kibit;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvFileSource;

import static org.junit.jupiter.api.Assertions.*;

class ClimbingStairsTest {

    private ClimbingStairs climbingStairs;

    @BeforeEach
    void setUp() {
        climbingStairs = new ClimbingStairs();
    }

    @ParameterizedTest(name = "when input number {0} then return {1}")
    @CsvFileSource(resources = "/climb-stairs-test-data.csv", numLinesToSkip = 1)
    void climbStairs(int inputNumber, int expectedResult) {
        assertEquals(expectedResult, climbingStairs.climbStairs(inputNumber));
    }

}