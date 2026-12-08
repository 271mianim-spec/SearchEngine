import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;

/** PROVIDED: A deliberately simple, consistent way to turn text into search terms. */
public final class TextTokenizer {
    private TextTokenizer() { }

    /** Lowercase words of at least 2 characters, in reading order; repeats are retained. */
    public static List<String> words(String text) {
        List<String> tokens = new ArrayList<>();
        if (text == null || text.isEmpty()) return tokens;
        for (String piece : text.toLowerCase(Locale.ROOT).split("[^a-z0-9]+")) {
            if (piece.length() >= 2) tokens.add(piece);
        }
        return tokens;
    }

    /** Distinct normalized words; useful when searching for multiple terms. */
    public static Set<String> uniqueWords(String text) {
        return new LinkedHashSet<>(words(text));
    }
}
