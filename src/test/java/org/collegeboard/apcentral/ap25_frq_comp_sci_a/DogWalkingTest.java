package org.collegeboard.apcentral.ap25_frq_comp_sci_a;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

import java.util.Map;
import java.util.stream.IntStream;

class DogWalkingTest {

    @Test
    void dogWalkShift() {
        final DogWalkCompany company = new DogWalkCompany(Map.of(7, 3, 8, 2, 9, 2, 10, 3));
        final DogWalker dogWalker = new DogWalker(3, company);
        IntStream.rangeClosed(7, 10).forEach(dogWalker::walkDogs);

        assertThat(dogWalker.dogWalkShift(7, 10)).isEqualTo(59);
    }
}
