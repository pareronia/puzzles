package org.collegeboard.apcentral.ap25_frq_comp_sci_a;

import java.util.HashMap;
import java.util.Map;
import java.util.stream.IntStream;

public class DogWalker {

    /** The maximum number of dogs this walker can walk simultaneously
     * per hour */
    private final int maxDogs;

    /** The dog-walking company this dog walker is associated with */
    private final DogWalkCompany company;

    private final Map<Integer, Integer> dogsWalked = new HashMap<>();

    /**
     * Assigns max to maxDogs and comp to company
     * Precondition: max > 0
     */
    public DogWalker(final int max, final DogWalkCompany comp) {
        this.maxDogs = max;
        this.company = comp;
    }

    /**
     * Takes at least one dog for a walk during the time specified by
     * hour, as described in part (a)
     * Preconditions: 0 <= hour <= 23
     * maxDogs > 0
     */
    public int walkDogs(final int hour) {
        final int dogs = Math.min(this.maxDogs, this.company.numAvailableDogs(hour));
        this.dogsWalked.put(hour, dogs);
        return dogs;
    }

    /**
     * Performs an entire dog-walking shift and returns the amount
     * earned, in dollars, as described in part (b)
     * Preconditions: 0 <= startHour <= endHour <= 23
     * maxDogs > 0
     */
    public int dogWalkShift(final int startHour, final int endHour) {
        return IntStream.rangeClosed(startHour, endHour).map(this::earned).sum();
    }

    private int earned(final int hour) {
        return this.dogsWalked.get(hour) * 5
                + (this.dogsWalked.get(hour) == this.maxDogs || (9 <= hour && hour <= 17) ? 3 : 0);
    }
}
