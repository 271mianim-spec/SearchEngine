import java.util.*;

/** STUDENT WORK: build and query an inverted index using Maps and Sets. */
public class SearchEngine {
    // Maps a word to the document filenames that contain that word.
    private final Map<String, Set<String>> index = new HashMap<>();

    // Maps a document filename to its unique words; useful for removing/replacing documents.
    // A document with no searchable words still belongs in this map.
    private final Map<String, Set<String>> documentWords = new HashMap<>();

    /**
     * TODO 1 (5 pts): Add or REPLACE one document in the inverted index.
     * - Use TextTokenizer.uniqueWords(text) (tokenization is provided).
     * - Record the document's terms in documentWords.
     * - For each unique term, store filename in index.get(term).
     * - When replacing an existing filename, first remove its OLD terms.
     * - Empty documents still count as indexed documents.
     */
    public void indexDocument(String filename, String text) {
        // TODO: implement
        removeDocument(filename);
        Set<String> uniqueText = TextTokenizer.uniqueWords(text);
        documentWords.put(filename, uniqueText);

        // IMPORTANT
        // For an empty query, missing word, or a single-word search containing multiple
        // distinct words, return an empty result. Removing a document only changes the
        // in-memory index; it does not delete the source file.

        for (String term : uniqueText) {
            Set<String> termSet = index.get(term);
            if (termSet == null) {
                termSet = new TreeSet<String>();
                index.put(term, termSet);
            }
            termSet.add(filename);
        }
    }

    /**
     * TODO 2 (2 pts): Return filenames containing ONE search word.
     * Normalization must match indexing: TextTokenizer.uniqueWords(query).
     * If the query has zero terms or MORE THAN ONE distinct term, return empty.
     * Never return an internal mutable Set directly; make a defensive copy.
     */
    public Set<String> searchWord(String query) {
        // TODO: implement
        Set<String> splitQuery = TextTokenizer.uniqueWords(query);
        if (splitQuery.size() != 1) {
            return new TreeSet<String>();
        }
        Set<String> words = index.get(splitQuery.iterator().next());
        if (words == null || words.isEmpty()) {
            return new TreeSet<String>();
        }
        return new TreeSet<String>(words);
    }

    /**
     * TODO 3 (3 pts): Return documents containing EVERY distinct query word.
     * This is set INTERSECTION (AND). No searchable words -> empty result.
     * Do not modify any Set held inside index.
     */
    public Set<String> searchAllWords(String query) {
        // TODO: implement
        Set<String> words = TextTokenizer.uniqueWords(query);

        TreeSet<String> results = null;

        for (String word : words) {
            Set<String> wordSet = index.get(word);
            if (wordSet == null) {
                return new TreeSet<String>();
            }
            TreeSet<String> individualResults = new TreeSet<String>(wordSet);
            if (results == null) {
                results = new TreeSet<String>(individualResults);
            } else {
                results.removeIf(result -> !individualResults.contains(result));
            }

        }

        if (results == null) {
            return new TreeSet<String>();
        }

        return results;
    }

    /**
     * TODO 4 (2 pts): Return documents containing AT LEAST ONE query word.
     * This is set UNION (OR). No searchable words -> empty result.
     */
    public Set<String> searchAnyWords(String query) {
        // TODO: implement
        Set<String> words = TextTokenizer.uniqueWords(query);

        TreeSet<String> results = new TreeSet<String>();

        for (String word : words) {
            Set<String> wordSet = index.get(word);
            if (wordSet == null) { continue; }
            TreeSet<String> individualResults = new TreeSet<String>(wordSet);
            if (individualResults.isEmpty()) {
                continue;
            }

            // source in sources
            results.addAll(individualResults);

        }

        return results;
    }

    /**
     * TODO 5 (3 pts): Remove a document from both maps.
     * Return false if filename was never indexed. Otherwise, remove it from
     * each word's posting set; delete empty word entries from index; return true.
     * This must also work for documents with no searchable words.
     */
    public boolean removeDocument(String filename) {
        // TODO: implement

        Set<String> words = documentWords.get(filename);
        Set<String> wordsToRemove = new HashSet<>();
        if (words == null) { return false; }
        for (String word : words) {
            Set<String> wordSet = index.get(word);
            wordSet.remove(filename);
            if (wordSet.isEmpty()) {
                wordsToRemove.add(word);
            }
        }

        for (String wordSet : wordsToRemove) {
            index.remove(wordSet);
        }

        documentWords.remove(filename);

        return true;
    }

    // PROVIDED: Accessors for the console menu and for checking your results.
    public int documentCount() { return documentWords.size(); }
    public int vocabularySize() { return index.size(); }
    public Set<String> documentNames() { return new TreeSet<>(documentWords.keySet()); }
}
