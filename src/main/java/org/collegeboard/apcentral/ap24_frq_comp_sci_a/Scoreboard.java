package org.collegeboard.apcentral.ap24_frq_comp_sci_a;

public class Scoreboard {

    private final String[] teams;
    private final int[] scores;
    private int active;

    public Scoreboard(final String team1, final String team2) {
        this.teams = new String[] {team1, team2};
        this.scores = new int[2];
        this.active = 0;
    }

    public void recordPlay(final int score) {
        if (score > 0) {
            this.scores[this.active] += score;
        } else {
            this.active = this.active == 0 ? 1 : 0;
        }
    }

    public String getScore() {
        return "%d-%d-%s".formatted(this.scores[0], this.scores[1], this.teams[this.active]);
    }
}
