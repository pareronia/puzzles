package org.collegeboard.apcentral.ap24_frq_comp_sci_a;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.NoSuchElementException;
import java.util.function.Predicate;

import org.junit.jupiter.api.Test;

class GridPathTest {

    @Test
    void getNextLoc() {
        final GridPath gridPath =
                new GridPath(
                        new int[][] {
                            {12, 3, 4, 13, 5},
                            {11, 21, 2, 14, 16},
                            {7, 8, 9, 15, 0},
                            {10, 17, 20, 19, 1},
                            {18, 22, 30, 25, 6},
                        });
        assertThat(gridPath.getNextLoc(0, 0)).matches(isAfter(0, 0));
        assertThat(gridPath.getNextLoc(1, 3)).matches(isBelow(1, 3));
        assertThat(gridPath.getNextLoc(2, 4)).matches(isBelow(2, 4));
        assertThat(gridPath.getNextLoc(4, 3)).matches(isAfter(4, 3));
        assertThatThrownBy(() -> gridPath.getNextLoc(4, 4))
                .isInstanceOf(NoSuchElementException.class);
    }

    @Test
    void sumPath() {
        final GridPath gridPath =
                new GridPath(
                        new int[][] {
                            {12, 30, 40, 25, 5},
                            {11, 3, 22, 15, 43},
                            {7, 2, 9, 4, 0},
                            {8, 33, 18, 6, 1},
                        });
        assertThat(gridPath.sumPath(1, 1)).isEqualTo(19);
    }

    private Predicate<GridPath.Location> isBelow(final int row, final int col) {
        return loc -> loc.getRow() == row + 1 && loc.getCol() == col;
    }

    private Predicate<GridPath.Location> isAfter(final int row, final int col) {
        return loc -> loc.getRow() == row && loc.getCol() == col + 1;
    }
}
