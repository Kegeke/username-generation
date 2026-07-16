package io.github.kegeke.usergeneration;

import io.github.kegeke.usergeneration.console.ConsoleUI;
import io.github.kegeke.usergeneration.model.UserGender;
import io.github.kegeke.usergeneration.storage.UserFileWriter;

/*
    Файлы вывода не закрываются в finally блоке
    Код сосредоточен в двух классах, все поля и методы static
    Неправильная работа с аргументами -s  и -f, они не взаимоисключающие
    Нет работы с длинной арифметикой, программа падает на больших числах
    Неинформативные ошибки
    Недостаточная декомпозиция
    Дублирование кода
    Можно задать конфликтующие аргументы программы
    Все данные вытаскиваются в память
 */

public class Main {
    static void main() {
        ConsoleUI ui = new ConsoleUI();

        try {
            int countOfUsers = ui.askCountUsers();
            UserGender userGender = ui.askGenderUsers();

            // boolean male
            // boolean female

            UserFileWriter.writeUsersToFile(countOfUsers);
            // Может быть закинуть в ConsoleUI
            System.out.println("Готово! Случайные пользователи записаны в файл");
        } finally {
            ui.close();
        }
    }
}
