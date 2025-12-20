package org.collegeboard.apcentral.ap24_frq_comp_sci_a;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.RepeatedTest;

class FeederTest {

    @RepeatedTest(100)
    void simulateOneDay() {
        assertThat(doSimulateOneDay(500, 12)).isBetween(0, 380);
        assertThat(doSimulateOneDay(1_000, 22)).isBetween(0, 780);
        assertThat(doSimulateOneDay(100, 5)).isBetween(0, 50);
    }

    @RepeatedTest(100)
    void simulateManyDays() {
    	assertThat(doSimulateManyDays(2_400, 10, 4)).isBetween(1, 4);
    	assertThat(doSimulateManyDays(250, 10, 5)).isBetween(1, 3);
    	assertThat(doSimulateManyDays(0, 5, 10)).isEqualTo(0);
    }

    private int doSimulateOneDay(final int start, final int numBirds) {
        final Feeder feeder = new Feeder(start);
        feeder.simulateOneDay(numBirds);
        return feeder.getCurrentFood();
    }

    private int doSimulateManyDays(final int start, final int numBirds, final int numDays) {
    	return new Feeder(start).simulateManyDays(numBirds, numDays);
    }
}
