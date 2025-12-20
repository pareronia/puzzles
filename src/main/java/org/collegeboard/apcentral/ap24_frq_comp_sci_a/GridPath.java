package org.collegeboard.apcentral.ap24_frq_comp_sci_a;

import java.util.Optional;
import java.util.stream.Stream;

public class GridPath {

    private final int[][] grid;

    public GridPath(final int[][] grid) {
        this.grid = grid;
    }

    public Location getNextLoc(final int row, final int col) {
        return getOptNextLoc(row, col).get();
    }

	private Optional<Location> getOptNextLoc(final int row, final int col) {
		return Stream.of(new Location(row + 1, col), new Location(row, col + 1))
                .filter(
                        loc ->
                                loc.getRow() < this.grid.length
                                        && loc.getCol() < this.grid[0].length)
                .min(
                        (loc1, loc2) ->
                                Integer.compare(
                                        this.grid[loc1.getRow()][loc1.getCol()],
                                        this.grid[loc2.getRow()][loc2.getCol()]));
	}

    public int sumPath(final int row, final int col) {
        Optional<Location> loc = Optional.of(new Location(row, col));
        int ans = 0;
        while (loc.isPresent()) {
            final int theRow = loc.get().getRow();
			final int theCol = loc.get().getCol();
			ans += this.grid[theRow][theCol];
            loc = this.getOptNextLoc(theRow, theCol);
        }
        return ans;
    }

    public static class Location {
        private final int theRow;
        private final int theCol;

        public Location(final int r, final int c) {
            theRow = r;
            theCol = c;
        }

        public int getRow() {
            return theRow;
        }

        public int getCol() {
            return theCol;
        }
    }
}
