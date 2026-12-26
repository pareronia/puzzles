package org.collegeboard.apcentral.ap25_frq_comp_sci_a;

import java.util.Random;

public class SumOrSameGame {

    private final int[][] puzzle;
    private final Random rand = new Random(System.currentTimeMillis());

    public int[][] getPuzzle() {
        return puzzle;
    }

    SumOrSameGame(final int[][] puzzle) {
        this.puzzle = puzzle;
    }

    /**
     * Creates a two-dimensional array and fills it with random integers,
     * as described in part (a)
     * Precondition: numRows > 0; numCols > 0
     */
    public SumOrSameGame(final int numRows, final int numCols) {
        this.puzzle = new int[numRows][numCols];
        for (int r = 0; r < numRows; r++) {
            for (int c = 0; c < numCols; c++) {
                this.puzzle[r][c] = 1 + this.rand.nextInt(9);
            }
        }
    }

    /**
     * Identifies and clears an element of puzzle that can be paired with
     * the element at the given row and column, as described in part (b)
     * Preconditions: row and col are valid row and column indices in puzzle.
     * The element at the given row and column is between 1 and 9, inclusive.
     */
    public boolean clearPair(final int row, final int col) {
        final int val1 = this.puzzle[row][col];
        for (int r = row; r < this.puzzle.length; r++) {
            for (int c = 0; c < this.puzzle[r].length; c++) {
                if (r == row && c == col) {
                    continue;
                }
                final int val2 = this.puzzle[r][c];
                if (val1 == val2 || val1 + val2 == 10) {
                    this.puzzle[r][c] = 0;
                    this.puzzle[row][col] = 0;
                    return true;
                }
            }
        }
        return false;
    }
}
