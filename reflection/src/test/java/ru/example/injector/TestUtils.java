package ru.example.injector;

import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.util.Properties;

/**
 * Вспомогательные методы для тестирования.
 * Только для использования в тестах!
 */
class TestUtils {

    /**
     * Создает инжектор с указанными свойствами.
     * Использует reflection для доступа к приватному конструктору.
     */
    static Injector createInjectorWithProperties(Properties properties) throws Exception {
        // Получаем приватный конструктор
        Constructor<Injector> constructor = Injector.class.getDeclaredConstructor(Properties.class);
        constructor.setAccessible(true);

        return constructor.newInstance(properties);
    }

    /**
     * Устанавливает свойства в существующий инжектор.
     */
    static void setProperties(Injector injector, Properties properties) throws Exception {
        Field propertiesField = Injector.class.getDeclaredField("properties");
        propertiesField.setAccessible(true);
        propertiesField.set(injector, properties);
    }

    private TestUtils() {
        // Утилитный класс
    }
}