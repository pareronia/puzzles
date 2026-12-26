package org.collegeboard.apcentral.ap25_frq_comp_sci_a;

public class Match {

    private final Competitor one;
    private final Competitor two;

    public Match(final Competitor one, final Competitor two) {
        this.one = one;
        this.two = two;
    }
    
    public Competitor getOne() {
        return one;
    }
    
    public Competitor getTwo() {
        return two;
    }
}
