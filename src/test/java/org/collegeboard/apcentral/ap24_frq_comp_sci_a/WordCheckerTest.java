package org.collegeboard.apcentral.ap24_frq_comp_sci_a;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;

import org.junit.jupiter.api.Test;

class WordCheckerTest {

    @Test
    void isWordChain() {
        assertThat(doIsWordChain("an", "band", "band", "abandon")).isTrue();
        assertThat(doIsWordChain("to", "too", "stool", "tools")).isFalse();
    }

    @Test
    void createList() {
    	final WordChecker wordList = wordList("catch", "bobcat", "catchacat", "cat", "at");
        assertThat(wordList.createList("cat")).containsExactly("ch", "chacat", "");
        assertThat(wordList.createList("catch")).containsExactly("", "acat");
        assertThat(wordList.createList("dog")).isEmpty();
    }

    private boolean doIsWordChain(final String... words) {
        return wordList(words).isWordChain();
    }

	private WordChecker wordList(final String... words) {
		return new WordChecker(List.of(words));
	}
}
