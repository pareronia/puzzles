package org.collegeboard.apcentral.ap25_frq_comp_sci_a;

import java.util.List;
import java.util.stream.IntStream;

public class Round {

    /** The list of competitors participating in this round */
    private final List<Competitor> competitorList;

    /** Initializes competitorList, as described in part (a) */
    public Round(final String[] names) {
        this.competitorList =
                IntStream.range(0, names.length)
                        .mapToObj(i -> new Competitor(names[i], i + 1))
                        .toList();
    }

    /**
     * Creates an ArrayList of Match objects for the next round
     * of the tournament, as described in part (b)
     * Preconditions: competitorList contains at least one element.
     * competitorList is ordered from best to worst rank.
     * Postcondition: competitorList is unchanged.
     */
    public List<Match> buildMatches() {
        final List<Competitor> competitors;
        if (this.competitorList.size() % 2 == 0) {
            competitors = this.competitorList;
        } else {
            competitors = this.competitorList.subList(1, this.competitorList.size());
        }
        final int last = competitors.size() - 1;
        return IntStream.range(0, competitors.size() / 2)
                .mapToObj(i -> new Match(competitors.get(i), competitors.get(last - i)))
                .toList();
    }
}
