package io.github.kegeke.usergeneration.console;

import io.github.kegeke.usergeneration.model.UserGender;

import java.util.Scanner;

public class ConsoleUI {

    ConsoleInput input;

    public ConsoleUI() {
        System.out.println("Бобро пожаловать в Генератор пользователей!");

        input = new ConsoleInput();
    }

    public int askCountUsers() {
        return input.readPositiveInt("Ведите количество пользователей (больше 0): ");
    }

    public UserGender askGenderUsers() {
        System.out.print("""
                Выберете пол:
                    1. Женщины
                    2. Мужчины
                    3. Смешанные
                """);

        int option = input.readIntInRange("Ваша опция (1-3): ", 1, 3);
        return UserGender.fromCode(option);
    }

    public void close() {
        input.close();
    }
}
