package ru.example.injector;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import ru.example.annotation.AutoInjectable;
import ru.example.interfaces.SomeInterface;
import ru.example.interfaces.SomeOtherInterface;
import ru.example.implementations.SomeImpl;
import ru.example.implementations.OtherImpl;
import ru.example.implementations.SODoer;

import java.lang.reflect.Field;
import java.util.Properties;

/**
 * Тесты для класса {@link Injector}.
 * Проверяют корректность внедрения зависимостей и обработку ошибок.
 *
 * @author Student Name
 * @version 1.0
 */
@DisplayName("Тестирование класса Injector")
class InjectorTest {

    static class TestBean {
        @AutoInjectable
        private SomeInterface field1;
        @AutoInjectable
        private SomeOtherInterface field2;

        public SomeInterface getField1() {
            return field1;
        }

        public SomeOtherInterface getField2() {
            return field2;
        }

        public String callMethods() {
            return field1.doSomething() + field2.doSomeOther();
        }
    }

    private Injector injector;
    private Injector testInjector;

    @BeforeEach
    void setUp() {
        injector = new Injector(); // Использует config.properties
        testInjector = new Injector("test-config.properties");
    }

    @Test
    @DisplayName("Внедрение зависимостей с основной конфигурацией")
    void testInjectWithDefaultConfig() {
        TestBean bean = new TestBean();

        assertNull(bean.getField1());
        assertNull(bean.getField2());

        TestBean injected = injector.inject(bean);

        assertNotNull(injected.getField1());
        assertNotNull(injected.getField2());
        assertTrue(injected.getField1() instanceof SomeImpl);
        assertTrue(injected.getField2() instanceof SODoer);
        assertEquals("AC", injected.callMethods());
    }

    @Test
    @DisplayName("Внедрение зависимостей с тестовой конфигурацией")
    void testInjectWithTestConfig() {
        TestBean bean = new TestBean();
        TestBean injected = testInjector.inject(bean);

        assertNotNull(injected.getField1());
        assertNotNull(injected.getField2());
        assertTrue(injected.getField1() instanceof OtherImpl);
        assertTrue(injected.getField2() instanceof SODoer);
        assertEquals("BC", injected.callMethods());
    }
    

    @Test
    @DisplayName("Ошибка при отсутствии конфигурационного файла")
    void testMissingConfigFile() {
        Exception exception = assertThrows(RuntimeException.class,
                () -> new Injector("non-existent.properties"));

        assertTrue(exception.getMessage().contains("не найден"));
    }

    @Test
    @DisplayName("Внедрение в объект без аннотированных полей")
    void testInjectIntoObjectWithoutAnnotations() {
        class SimpleBean {
            private String name = "test";

            public String getName() {
                return name;
            }
        }

        SimpleBean bean = new SimpleBean();
        SimpleBean result = injector.inject(bean);

        assertSame(bean, result);
        assertEquals("test", bean.getName());
    }

    @Test
    @DisplayName("Получение копии конфигурации")
    void testGetProperties() {
        Properties props = injector.getProperties();
        assertNotNull(props);

        // Проверяем, что это действительно копия
        props.setProperty("test.key", "test.value");

        // Оригинальные свойства не должны измениться
        Properties originalProps = injector.getProperties();
        assertNull(originalProps.getProperty("test.key"));
    }

    @Test
    @DisplayName("Создание инжектора с пустым конструктором")
    void testDefaultConstructor() {
        Injector defaultInjector = new Injector();
        assertNotNull(defaultInjector);

        // Должен использовать config.properties по умолчанию
        TestBean bean = new TestBean();
        TestBean injected = defaultInjector.inject(bean);
        assertNotNull(injected.getField1());
        assertTrue(injected.getField1() instanceof SomeImpl);
    }

    @Test
    @DisplayName("Обработка класса без аннотаций")
    void testClassWithoutInjectableFields() {
        class NoInjectableFields {
            private String normalField = "test";
            private int number = 42;
        }

        NoInjectableFields obj = new NoInjectableFields();
        NoInjectableFields result = injector.inject(obj);

        assertSame(obj, result);
        assertEquals("test", obj.normalField);
        assertEquals(42, obj.number);
    }

    @Test
    @DisplayName("Ошибка при отсутствии реализации в конфигурации")
    void testMissingImplementation() throws Exception {
        // Создаем инжектор с пустой конфигурацией
        Injector emptyInjector = new Injector();
        Field propertiesField = Injector.class.getDeclaredField("properties");
        propertiesField.setAccessible(true);
        Properties emptyProps = new Properties();
        propertiesField.set(emptyInjector, emptyProps);

        TestBean bean = new TestBean();

        Exception exception = assertThrows(RuntimeException.class,
                () -> emptyInjector.inject(bean));

        assertTrue(exception.getMessage().contains("не указана реализация"));
    }
}