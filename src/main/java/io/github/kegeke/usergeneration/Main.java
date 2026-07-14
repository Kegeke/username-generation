package io.github.kegeke.usergeneration;

import io.github.kegeke.usergeneration.generator.UserGenerator;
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
        UserFileWriter.writeUsersToFile();
    }
}
