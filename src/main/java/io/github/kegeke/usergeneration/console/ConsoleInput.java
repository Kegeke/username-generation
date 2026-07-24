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
            System.out.print(prompt);
            try {
                int num = Integer.parseInt(scanner.nextLine().trim());
                if (isNumberInRange(num, min, max)) {
                    return num;
                }
                System.out.println("Введите число больше 0. Ваше число: " + num);
            } catch (NumberFormatException e) {
                System.out.println("Ошибка: введите число!");
            }
        }
    }

    public int readPositiveInt(String prompt) {
        return readIntInRange(prompt, 1, Integer.MAX_VALUE);
    }

    private boolean isNumberInRange(int num, int min, int max) {
        return num >= min && num <= max;
    }

    public void close() {
        scanner.close();
    }
}
