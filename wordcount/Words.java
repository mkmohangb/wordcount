import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Words implements Iterable<String> {

    private final String text;
    private static final Pattern WORD_PATTERN = Pattern.compile("\\b\\w+\\b");

    public Words(String text) {
        this.text = text;
    }

    @Override
    public Iterator<String> iterator() {
        return new WordIterator();
    }

    private class WordIterator implements Iterator<String> {
        private final Matcher matcher;
        private String nextWord;

        public WordIterator() {
            matcher = WORD_PATTERN.matcher(text);
            findNextWord();
        }

        @Override
        public boolean hasNext() {
            return nextWord != null;
        }

        @Override
        public String next() {
            if (nextWord == null) {
                throw new NoSuchElementException();
            }
            String currentWord = nextWord;
            findNextWord();
            return currentWord;
        }

        private void findNextWord() {
            if (matcher.find()) {
                nextWord = matcher.group().toLowerCase(); // Convert to lowercase for case-insensitive counting
            } else {
                nextWord = null;
            }
        }
    }
}
