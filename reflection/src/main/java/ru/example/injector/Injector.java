package ru.example.injector;

import ru.example.annotation.AutoInjectable;
import java.io.InputStream;
import java.lang.reflect.Field;
import java.util.Properties;

/**
 * Класс для внедрения зависимостей на основе рефлексии и конфигурационного файла.
 * Ищет поля, помеченные аннотацией {@link AutoInjectable}, и инициализирует их
 * экземплярами классов, указанных в файле properties.
 *
 * @author Student Name
 * @version 1.2
 */
public class Injector {

    private final Properties properties;

    /**
     * Конструктор по умолчанию. Загружает конфигурацию из файла config.properties
     * в корне classpath.
     *
     * @throws RuntimeException если файл config.properties не найден или поврежден
     */
    public Injector() {
        this("config.properties");
    }

    /**
     * Конструктор с указанием пути к конфигурационному файлу.
     *
     * @param configFileName имя файла конфигурации в classpath
     * @throws RuntimeException если файл не найден или поврежден
     */
    public Injector(String configFileName) {
        properties = new Properties();
        try (InputStream input = getClass().getClassLoader()
                .getResourceAsStream(configFileName)) {
            if (input == null) {
                throw new RuntimeException(
                        "Конфигурационный файл не найден: " + configFileName
                );
            }
            properties.load(input);
        } catch (RuntimeException e) {
            throw e;
        } catch (Exception e) {
            throw new RuntimeException(
                    "Ошибка загрузки конфигурации из файла: " + configFileName, e
            );
        }
    }

    /**
     * Конструктор для тестирования с готовыми свойствами.
     * Только для тестового использования!
     */
    Injector(Properties properties) {
        this.properties = new Properties();
        this.properties.putAll(properties);
    }

    /**
     * Внедряет зависимости в переданный объект.
     * Ищет все поля с аннотацией {@link AutoInjectable} и инициализирует их
     * соответствующими реализациями из конфигурации.
     *
     * @param <T> тип объекта
     * @param object объект для внедрения зависимостей
     * @return тот же объект с инициализированными зависимостями
     * @throws RuntimeException если:
     *         - не найдена реализация для интерфейса
     *         - класс реализации не может быть создан
     *         - поле недоступно для записи
     */
    public <T> T inject(T object) {
        Class<?> clazz = object.getClass();

        for (Field field : clazz.getDeclaredFields()) {
            if (field.isAnnotationPresent(AutoInjectable.class)) {
                Class<?> fieldType = field.getType();
                String implementationClassName = properties.getProperty(fieldType.getName());

                if (implementationClassName == null || implementationClassName.isBlank()) {
                    throw new RuntimeException(
                            "Для интерфейса " + fieldType.getName() +
                                    " не указана реализация в конфигурации"
                    );
                }

                try {
                    Class<?> implementationClass = Class.forName(implementationClassName.trim());
                    Object implementationInstance = implementationClass
                            .getDeclaredConstructor()
                            .newInstance();

                    field.setAccessible(true);
                    field.set(object, implementationInstance);
                } catch (ClassNotFoundException e) {
                    throw new RuntimeException(
                            "Класс реализации не найден: " + implementationClassName, e
                    );
                } catch (NoSuchMethodException e) {
                    throw new RuntimeException(
                            "Класс " + implementationClassName +
                                    " не имеет публичного конструктора по умолчанию", e
                    );
                } catch (Exception e) {
                    throw new RuntimeException(
                            "Ошибка создания экземпляра класса: " + implementationClassName, e
                    );
                }
            }
        }
        return object;
    }

    /**
     * Возвращает загруженную конфигурацию (копию).
     *
     * @return копия набора свойств конфигурации
     */
    public Properties getProperties() {
        Properties copy = new Properties();
        copy.putAll(properties);
        return copy;
    }
}