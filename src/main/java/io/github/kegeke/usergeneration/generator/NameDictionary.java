package io.github.kegeke.usergeneration.generator;

import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.List;

public class NameDictionary {

    private static List<String> FIRST_NAMES;
    private static List<String> LAST_NAMES;

    static {
        try {
            FIRST_NAMES = Files.readAllLines(
                    Paths.get(NameDictionary.class.getResource("/first_name_RU.txt").toURI()));
            LAST_NAMES = Files.readAllLines(
                    Paths.get(NameDictionary.class.getResource("/last_name_RU.txt").toURI()));
        } catch (Exception e) {
            throw new RuntimeException("Не удалось загрузить имена: ", e);
        }
    }

    public static List<String> getFirstNames() {
        return FIRST_NAMES;
    }

    public static List<String> getLastNames() {
        return LAST_NAMES;
    }
}
