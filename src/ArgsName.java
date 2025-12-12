import lombok.Data;

import java.io.File;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
@Data
public class ArgsName {
    //-d=c:  -n=*.?xt -t=mask -o=log.txt
    /**
     * Основные компоненты:
     *
     * main метод для запуска
     *
     * Класс для парсинга аргументов командной строки +
     *
     * Класс для поиска файлов - Чекнуть FileVisitor
     *
     * Класс для записи результатов
     */
    private final Map<String, String> values = new HashMap<>();
    private static ArgsName names = new ArgsName();
    public static String directory = names.get("d");
    public static String name = names.get("n");
    private String type = names.get("t");
    private String output = names.get("o");

    public String get(String key) {
        String rls = values.get(key);
        if (rls == null) {
            throw new IllegalArgumentException(String.format("This key: '%s' is missing", key));
        }
        return rls;
    }
/*
    public static void main(String[] args) {
        names.parse(args);
        Collection<String> collection = names.values.values();
        for (String str : collection) {
            System.out.println(str);
        }
        validate(args);
    }
*/
    private void parse(String[] args) {
        for (String str : args) {
            int index = str.strip().indexOf("=");
            String key = str.substring(1, index);
            String value = str.substring(index + 1);
            values.put(key, value);
        }
    }

    public static void validate(String[] str) {
        if (str.length != 4) {
            throw new IllegalArgumentException("Arguments != 4");
        }
        if (str[1].isEmpty()) {
            throw new IllegalArgumentException("Second argument is null");
        }
        if (str[2].isEmpty()) {
            throw new IllegalArgumentException("Third argument is null");
        }
        if (!str[3].matches(".*\\.txt$")) {
            throw new IllegalArgumentException("The \".txt\" extension is missing.");
        }
        validateParams(new String[]{names.get("d")});
    }

    public static void validateParams(String[] str) {
        File file = new File(str[0]);
        if (!file.isDirectory()) {
            throw new IllegalArgumentException(String.format("Not directory %s", file.getAbsoluteFile()));
        }
    }

}
