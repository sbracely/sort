package io.github.sbracely.strategy;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;

public class StrategySortTest {

    @ParameterizedTest(name = "{0} should sort {1}")
    @MethodSource("sortingCases")
    @DisplayName("Sorting strategies should produce ascending order")
    void shouldSortValues(String strategyName, IntArraySorter sorter, String caseName, int[] values, int[] expected) {
        sorter.sort(values);

        assertArrayEquals(expected, values);
    }

    @ParameterizedTest(name = "{0} should handle null input")
    @MethodSource("strategies")
    @DisplayName("Sorting strategies should ignore null input")
    void shouldHandleNullInput(String strategyName, IntArraySorter sorter) {
        sorter.sort(null);
    }

    private static Stream<Arguments> sortingCases() {
        return strategies().flatMap(strategy -> {
                    String strategyName = (String) strategy.get()[0];
                    IntArraySorter sorter = (IntArraySorter) strategy.get()[1];
                    return Stream.of(
                            Arguments.of(strategyName, sorter, "an unordered array", new int[]{5, 3, 1, 4, 2}, new int[]{1, 2, 3, 4, 5}),
                            Arguments.of(strategyName, sorter, "an ordered array", new int[]{1, 2, 3, 4, 5}, new int[]{1, 2, 3, 4, 5}),
                            Arguments.of(strategyName, sorter, "duplicate and negative values", new int[]{3, -1, 3, 0, -5, 2}, new int[]{-5, -1, 0, 2, 3, 3}),
                            Arguments.of(strategyName, sorter, "an empty array", new int[]{}, new int[]{}),
                            Arguments.of(strategyName, sorter, "a single-element array", new int[]{42}, new int[]{42})
                    );
                }
        );
    }

    private static Stream<Arguments> strategies() {
        return Stream.of(
                Arguments.of("Bubble", (IntArraySorter) Bubble::sort),
                Arguments.of("Selection", (IntArraySorter) Selection::sort)
        );
    }

    @FunctionalInterface
    private interface IntArraySorter {
        void sort(int[] values);
    }
}
