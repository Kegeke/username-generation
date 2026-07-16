package io.github.kegeke.usergeneration.console;

import lombok.AllArgsConstructor;

import java.util.Scanner;

@AllArgsConstructor
public class ConsoleInput {

    private final Scanner scanner;

    public ConsoleInput() {
        this.scanner = new Scanner(System.in);
    }

    public int readIntInRange(String prompt, int min, int max) {
        while (true) {
            System.out.println(prompt);
            try {
                int count = Integer.parseInt(scanner.nextLine().trim());
                if (count >= min && count <= max) {
                    return count;
                }
                System.out.println("Введите число больше 0. Ваше число: " + count);
            } catch (NumberFormatException e) {
                System.out.println("Ошибка: введите число!");
            }
        }
    }

    public int readPositiveInt(String prompt) {
        return readIntInRange(prompt, 1, Integer.MAX_VALUE);
    }

    public void close() {
        scanner.close();
    }
}
