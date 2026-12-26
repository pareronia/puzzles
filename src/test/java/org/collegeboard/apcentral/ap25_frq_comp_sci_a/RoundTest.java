package org.collegeboard.apcentral.ap25_frq_comp_sci_a;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Set;

class RoundTest {

    @Test
    void testOdd() {
        final Round round = new Round(new String[] {"Alex", "Ben", "Cara"});
        final List<Match> matches = round.buildMatches();

        assertThat(matches)
                .map(m -> Set.of(m.getOne().getName(), m.getTwo().getName()))
                .containsExactlyInAnyOrder(Set.of("Ben", "Cara"));
    }

    @Test
    void testEven() {
        final Round round = new Round(new String[] {"Rei", "Sam", "Vi", "Tim"});
        final List<Match> matches = round.buildMatches();

        assertThat(matches)
                .map(m -> Set.of(m.getOne().getName(), m.getTwo().getName()))
                .containsExactlyInAnyOrder(Set.of("Rei", "Tim"), Set.of("Sam", "Vi"));
    }
}
