public class IndexingTester {
    public static void main(String[] args) {
        SearchEngine searchEngine = new SearchEngine();
        System.out.println("Added Doc");
        searchEngine.indexDocument("test.txt", "Hello World");

        System.out.println(searchEngine.documentCount());
        System.out.println(!searchEngine.searchWord("Hello").isEmpty());
        // returns the doc count and if the word exists, which should be 1 and true

        System.out.println("Reindexed Doc");
        searchEngine.indexDocument("test.txt", "How are you");
        // reindexed with new text, no more Hello World

        System.out.println(searchEngine.documentCount());
        System.out.println(!searchEngine.searchWord("are").isEmpty());
        System.out.println(!searchEngine.searchWord("Hello").isEmpty());
        // returns the doc count, if "are" exists, and if "Hello" exists, which should be 1, true, and false
    }
}
