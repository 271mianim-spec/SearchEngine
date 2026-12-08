import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

/** PROVIDED: Locates all .txt documents in one folder and loads UTF-8 text. */
public final class DocumentLoader {
    private DocumentLoader() { }

    public static List<Path> textFiles(Path folder) throws IOException {
        if (!Files.isDirectory(folder)) {
            throw new IOException("Document folder not found: " + folder);
        }
        List<Path> files = new ArrayList<>();
        try (java.util.stream.Stream<Path> paths = Files.list(folder)) {
            paths.filter(Files::isRegularFile)
                 .filter(p -> p.getFileName().toString().toLowerCase().endsWith(".txt"))
                 .forEach(files::add);
        }
        files.sort(Comparator.comparing(p -> p.getFileName().toString()));
        return files;
    }

    public static String read(Path file) throws IOException {
        return Files.readString(file, StandardCharsets.UTF_8);
    }
}
