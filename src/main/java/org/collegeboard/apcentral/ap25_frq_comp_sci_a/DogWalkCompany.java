package org.collegeboard.apcentral.ap25_frq_comp_sci_a;

import java.util.HashMap;
import java.util.Map;

public class DogWalkCompany {

    private Map<Integer, Integer> available = new HashMap<>();

    public DogWalkCompany(final Map<Integer, Integer> available) {
        this.available = available;
    }

    /**
     * Returns the number of dogs, always greater than 0, that are available
     * for a walk during the time specified by hour
     * Precondition: 0 <= hour <= 23
     */
    public int numAvailableDogs(final int hour) {
        return this.available.get(hour);
    }

    /**
     * Decreases, by numberDogsWalked, the number of dogs available for a walk
     * during the time specified by hour
     * Preconditions: 0 <= hour <= 23
     * numberDogsWalked > 0
     */
    public void updateDogs(final int hour, final int numberDogsWalked) {
        this.available.merge(hour, -numberDogsWalked, Integer::sum);
    }
}
