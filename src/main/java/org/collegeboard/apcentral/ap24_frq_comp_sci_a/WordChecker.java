package org.collegeboard.apcentral.ap24_frq_comp_sci_a;

import java.util.List;
import java.util.stream.IntStream;

public class WordChecker {

    private final List<String> wordList;

    public WordChecker(final List<String> wordList) {
        this.wordList = wordList;
    }

    public boolean isWordChain() {
        return IntStream.range(1, this.wordList.size())
                .allMatch(i -> this.wordList.get(i).indexOf(this.wordList.get(i - 1)) != -1);
    }

    public List<String> createList(final String target) {
        return this.wordList.stream()
                .filter(word -> word.startsWith(target))
                .map(word -> word.substring(target.length()))
                .toList();
    }
}
