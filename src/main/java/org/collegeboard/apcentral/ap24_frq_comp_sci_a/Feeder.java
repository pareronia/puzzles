package org.collegeboard.apcentral.ap24_frq_comp_sci_a;

import java.util.Random;

public class Feeder {

    private final Random rand = new Random(System.nanoTime());

    private int currentFood;

    public Feeder(final int currentFood) {
        this.currentFood = currentFood;
    }

    public void simulateOneDay(final int numBirds) {
        final boolean bear = rand.nextFloat() >= 0.95f;
        if (bear) {
            this.currentFood = 0;
        } else {
            final int amount = 10 + rand.nextInt(41);
            this.currentFood = Math.max(0, this.currentFood - numBirds * amount);
        }
    }

    public int simulateManyDays(final int numBirds, final int numDays) {
    	if (this.currentFood == 0) {
    		return 0;
    	}
    	for (int i = 1; i <= numDays; i++) {
    		simulateOneDay(numBirds);
    		if (this.currentFood == 0) {
    			return i;
    		}
		}
        return numDays;
    }

    public int getCurrentFood() {
        return currentFood;
    }
}
