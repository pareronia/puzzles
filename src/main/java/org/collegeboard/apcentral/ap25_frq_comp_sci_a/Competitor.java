package org.collegeboard.apcentral.ap25_frq_comp_sci_a;

public class Competitor {

    /** The competitor’s name and rank */
    private final String name;
    final int rank;

    /**
     * Assigns n to name and initialRank to rank
     * Precondition: initialRank >= 1
     */
    public Competitor(final String n, final int initialRank) {
        this.name = n;
        this.rank = initialRank;
    }

    public String getName() {
        return this.name;
    }
}
