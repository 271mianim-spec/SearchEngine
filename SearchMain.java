import java.io.IOException;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.Set;
import java.util.Scanner;

/** PROVIDED: Command-line menu. Students implement the SearchEngine methods. */
public class SearchMain {
    public static void main(String[] args) {
        Path folder = Path.of(args.length > 0 ? args[0] : "data/docs");
        HashMap<String, String> originalText = new HashMap<>();
        SearchEngine engine = new SearchEngine();
        try {
            for (Path file : DocumentLoader.textFiles(folder)) {
                String documentName = file.getFileName().toString();
                String fileText = DocumentLoader.read(file);
                originalText.put(documentName, fileText);
                engine.indexDocument(documentName, fileText);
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

                    Set<String> matches = choice.equals("1") ? engine.searchWord(query)
                            : choice.equals("2") ? engine.searchAllWords(query)
                            : engine.searchAnyWords(query);

                    String[] matchesArray = matches.toArray(new String[0]);

                    display("Matches", matchesArray);

                    if (matchesArray.length == 0) {
                        continue;
                    }

                    System.out.println("\nEnter the corresponding number to open that result. (Type `back` to go back to menu)");
                    System.out.print("> ");
                    String matchQueryString = in.nextLine();
                    if (matchQueryString.equalsIgnoreCase("back")) {
                        continue;
                    }
                    try {
                        int matchQuery = Integer.parseInt(matchQueryString)-1;
                        if (matchQuery >= 0 && matchQuery < matchesArray.length) {
                            String fileToOpen = matchesArray[matchQuery];
                            System.out.println("___");
                            System.out.println("File Name: " + fileToOpen+"\n___");
                            System.out.println("Matched words are surrounded by red \u001B[31m*stars*\u001B[0m");

                            String docText = originalText.get(fileToOpen);
                            String highlightedDocText = docText;

                            Set<String> queryUniqueWords = TextTokenizer.uniqueWords(query);
                            for  (String word : queryUniqueWords) {
                                highlightedDocText = highlightedDocText.replaceAll("(?i)"+word, "\u001B[31m*$0*\u001B[0m");
                            }



                            System.out.println(highlightedDocText);
                            System.out.println("---");
                        }
                    } catch (NumberFormatException e) {
                        System.out.println("Invalid query string. You will be sent back to the menu.");

                    }


                } else {
                    System.out.println("Please enter one of the listed choices.");
                }
            }
        }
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
                System.out.println((i+1)+" - " + name);
            }
        }
    }
}
