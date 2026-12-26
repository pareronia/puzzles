package org.collegeboard.apcentral.ap25_frq_comp_sci_a;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class SumOrSameGameTest {

    @Test
    void test1() {
        final SumOrSameGame puzzle =
                new SumOrSameGame(new int[][] {{0, 7, 9, 0}, {7, 4, 1, 6}, {8, 4, 1, 8}});
        final boolean ans = puzzle.clearPair(0, 1);

        assertThat(ans).isTrue();
        assertThat(puzzle.getPuzzle())
                .isEqualTo(new int[][] {{0, 0, 9, 0}, {0, 4, 1, 6}, {8, 4, 1, 8}});
    }

    @Test
    void test2() {
        final SumOrSameGame puzzle =
                new SumOrSameGame(new int[][] {{1, 2, 3, 4}, {5, 6, 7, 8}, {5, 4, 1, 2}});
        final boolean ans = puzzle.clearPair(2, 2);

        assertThat(ans).isFalse();
        assertThat(puzzle.getPuzzle())
                .isEqualTo(new int[][] {{1, 2, 3, 4}, {5, 6, 7, 8}, {5, 4, 1, 2}});
    }

    @Test
    void test3() {
        final SumOrSameGame puzzle =
                new SumOrSameGame(new int[][] {{8, 1, 0, 5}, {0, 4, 3, 6}, {3, 4, 5, 8}});
        final boolean ans = puzzle.clearPair(1, 1);

        assertThat(ans).isTrue();
        assertThat(puzzle.getPuzzle())
                .isEqualTo(new int[][] {{8, 1, 0, 5}, {0, 0, 3, 0}, {3, 4, 5, 8}});
    }

    @Test
    void test4() {
        final SumOrSameGame puzzle =
                new SumOrSameGame(new int[][] {{1, 7, 9}, {2, 6, 5}, {4, 4, 4}});
        final boolean ans = puzzle.clearPair(0, 2);

        assertThat(ans).isTrue();
        assertThat(puzzle.getPuzzle()).isEqualTo(new int[][] {{0, 7, 0}, {2, 6, 5}, {4, 4, 4}});
    }
}
