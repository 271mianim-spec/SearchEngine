import java.io.IOException;
import java.nio.file.Path;
import java.util.Set;
import java.util.Scanner;

/** PROVIDED: Command-line menu. Students implement the SearchEngine methods. */
public class SearchMain {
    public static void main(String[] args) {
        Path folder = Path.of(args.length > 0 ? args[0] : "data/docs");
        SearchEngine engine = new SearchEngine();
        try {
            for (Path file : DocumentLoader.textFiles(folder)) {
                String documentName = file.getFileName().toString();
                engine.indexDocument(documentName, DocumentLoader.read(file));
            }
        } catch (IOException e) {
            System.err.println("Cannot load documents: " + e.getMessage());
            return;
        }

        System.out.println("MINI SEARCH ENGINE");
        System.out.println("Loaded " + engine.documentCount() + " documents from " + folder);
        System.out.println("Indexed " + engine.vocabularySize() + " distinct terms.");
        System.out.println("Searches ignore capitalization and punctuation.");

        try (Scanner in = new Scanner(System.in)) {
            while (true) {
                System.out.println("\n1. Search one word");
                System.out.println("2. Search ALL words (AND)");
                System.out.println("3. Search ANY words (OR)");
                System.out.println("4. List indexed documents");
                System.out.println("5. Remove a document from the index");
                System.out.println("6. Index statistics");
                System.out.println("0. Exit");
                System.out.print("Choice: ");
                if (!in.hasNextLine()) return;
                String choice = in.nextLine().trim();
                if (choice.equals("0")) return;
                if (choice.equals("4")) {
                    display("Indexed documents", engine.documentNames());
                } else if (choice.equals("6")) {
                    System.out.println("Documents: " + engine.documentCount());
                    System.out.println("Distinct indexed terms: " + engine.vocabularySize());
                } else if (choice.equals("5")) {
                    System.out.print("Exact filename to remove: ");
                    if (!in.hasNextLine()) return;
                    String name = in.nextLine().trim();
                    System.out.println(engine.removeDocument(name) ? "Removed: " + name
                                                                  : "No such indexed document.");
                } else if (choice.equals("1") || choice.equals("2") || choice.equals("3")) {
                    System.out.print("Search terms: ");
                    if (!in.hasNextLine()) return;
                    String query = in.nextLine();

                    String formattedQuery = formatQuery(query);

                    Set<String> matches = choice.equals("1") ? engine.searchWord(formattedQuery)
                            : choice.equals("2") ? engine.searchAllWords(formattedQuery)
                            : engine.searchAnyWords(formattedQuery);

                    String[] matchesArray = matches.toArray(new String[0]);

                    display("Matches", matchesArray);
                } else {
                    System.out.println("Please enter one of the listed choices.");
                }
            }
        }
    }

    private static String formatQuery(String query) {
        String formattedQuery = query.trim().toLowerCase();
        // source in sources readme
        formattedQuery = formattedQuery.replaceAll("\\p{Punct}", "");
        System.out.println("Query: " + formattedQuery);
        return formattedQuery;
    }

    private static void display(String label, Set<String> names) {
        System.out.println(label + " (" + names.size() + "):");
        if (names.isEmpty()) {
            System.out.println("  No matches.");
        } else {
            for (String name : names) System.out.println("  " + name);
        }
    }

    private static void display(String label, String[] names) {
        System.out.println(label + " (" + names.length + "):");
        if (names.length == 0) {
            System.out.println("  No matches.");
        } else {
            for (int i = 0; i < names.length; i++) {
                String name = names[i];
                System.out.println(i+". " + name);
            }
        }
    }
}
