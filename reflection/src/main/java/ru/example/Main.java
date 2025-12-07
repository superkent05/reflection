package ru.example;

import ru.example.injector.Injector;
import ru.example.beans.SomeBean;

/**
 * Демонстрационный класс для работы с DI-контейнером.
 *
 * @author Student Name
 * @version 1.0
 */
public class Main {

    /**
     * Точка входа в приложение.
     *
     * @param args аргументы командной строки (не используются)
     */
    public static void main(String[] args) {
        System.out.println("=== Демонстрация внедрения зависимостей ===\n");

        // Создание и инициализация бина
        SomeBean bean = new SomeBean();
        System.out.println("До внедрения:");
        System.out.println("field1: " + bean.getField1());
        System.out.println("field2: " + bean.getField2());

        // Внедрение зависимостей
        Injector injector = new Injector();
        SomeBean injected = injector.inject(bean);

        System.out.println("\nПосле внедрения:");
        System.out.println("field1: " + injected.getField1());
        System.out.println("field2: " + injected.getField2());

        String result = injected.foo();
        System.out.println("\nРезультат выполнения foo(): " + result);

        System.out.println("\n=== Завершение работы ===");
    }
}