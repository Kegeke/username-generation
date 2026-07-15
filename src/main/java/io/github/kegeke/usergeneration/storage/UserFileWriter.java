package io.github.kegeke.usergeneration.storage;

import io.github.kegeke.usergeneration.generator.UserGenerator;
import io.github.kegeke.usergeneration.model.User;

import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;

public class UserFileWriter {

    public static void writeUsersToFile(int countOfUsers) {
        Path file = Paths.get("users.txt");

        try (BufferedWriter writer = Files.newBufferedWriter(file, StandardOpenOption.CREATE)) {
            for (int i = 0; i < countOfUsers; i++) {
                User user = UserGenerator.generateRandomUser();
                writer.write(user.toString());
                writer.newLine();
            }
        } catch (IOException e) {
            throw new RuntimeException("Ошибка при записи в файл: " + e);
        }
    }
}
