package org.collegeboard.apcentral.ap24_frq_comp_sci_a;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class ScoreboardTest {

	@Test
	void test() {
		final Scoreboard game = new Scoreboard("Red", "Blue");
		assertThat(game.getScore()).isEqualTo("0-0-Red");
		game.recordPlay(1);
		assertThat(game.getScore()).isEqualTo("1-0-Red");
		game.recordPlay(0);
		assertThat(game.getScore()).isEqualTo("1-0-Blue");
		assertThat(game.getScore()).isEqualTo("1-0-Blue");
		game.recordPlay(3);
		assertThat(game.getScore()).isEqualTo("1-3-Blue");
		game.recordPlay(1);
		game.recordPlay(0);
		assertThat(game.getScore()).isEqualTo("1-4-Red");
		game.recordPlay(0);
		game.recordPlay(4);
		game.recordPlay(0);
		assertThat(game.getScore()).isEqualTo("1-8-Red");
		final Scoreboard match = new Scoreboard("Lions", "Tigers");
		assertThat(match.getScore()).isEqualTo("0-0-Lions");
		assertThat(game.getScore()).isEqualTo("1-8-Red");
	}
}
