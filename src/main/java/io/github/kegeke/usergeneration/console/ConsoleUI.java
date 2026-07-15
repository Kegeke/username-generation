package io.github.kegeke.usergeneration.console;

import io.github.kegeke.usergeneration.model.UserGender;

import java.util.Scanner;

public class ConsoleUI {

    private final Scanner scanner;

    public ConsoleUI() {
        this.scanner = new Scanner(System.in);

        // Спорно, что этот кусочек кода должен находиться здесь
        System.out.println("Бобро пожаловать в Генератор пользователей!");
    }

    public int askCountUsers() {
        System.out.print("Введите количество пользователей: ");
        return scanner.nextInt();
    }

    public UserGender askGenderUsers() {
        System.out.print("""
                Выберете пол:
                    1. Женщины
                    2. Мужчины
                    3. Смешанные
                """);
        System.out.print("Опция (1-3): ");
        int choice = scanner.nextInt();

        return UserGender.fromCode(choice);
    }

    public void closeScanner() {
        scanner.close();
    }
}
