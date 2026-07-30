package io.github.kegeke.usergeneration.generator;

import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import java.util.Properties;

public class DictionaryFemaleNames {

    private final static Properties PROPERTIES = new Properties();

    private static List<String> FIRST_NAME;
    private static List<String> LAST_NAME;

    static {
        loadProperties();
        FIRST_NAME = loadNameList(getProperty("female.first.name"));
        LAST_NAME = loadNameList(getProperty("female.last.name"));
    }

    private static void loadProperties() {
        try (InputStream input =
                     NameDictionary.class.getResourceAsStream("config.properties")) {
            if (input == null) {
                throw new RuntimeException("config.propeties не найден в classpath");
            }
            PROPERTIES.load(input);
        } catch (Exception e) {
            throw new RuntimeException("Не удалось загрузить config.properties", e);
        }
    }

    private static String getProperty(String key) {
        String value = PROPERTIES.getProperty(key);
        if (value == null || value.trim().isEmpty()) {
            throw new RuntimeException("Отсутствует свойство: " + key);
        }
        return value.trim();
    }

    private static List<String> loadNameList(String fileName) {
        try {
            String resourcePath = "/" + fileName;
            return Files.readAllLines(
                    Paths.get(DictionaryFemaleNames.class.getResource(resourcePath).toURI())
            );
        } catch (Exception e) {
            throw new RuntimeException("Не удалось загрузить указанные файлы: " + fileName, e);
        }
    }

}
