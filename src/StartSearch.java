import java.io.IOException;
import java.nio.file.Path;
import java.nio.file.Paths;

public class StartSearch {
    public static void main(String[] args) throws IOException {
        Path start = Paths.get(args[0]);
        ArgsName.validateParams(args);

        SearchFiles.search(Paths.get(ArgsName.name), path -> path.toFile().getName().contains(ArgsName.directory)).forEach(System.out::println);
    }
}
