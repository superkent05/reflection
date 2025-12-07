package ru.example.beans;

import ru.example.annotation.AutoInjectable;
import ru.example.interfaces.SomeInterface;
import ru.example.interfaces.SomeOtherInterface;

/**
 * Класс, содержащий поля для внедрения зависимостей.
 * Демонстрирует работу DI-контейнера.
 *
 * @author Student Name
 * @version 1.0
 */
public class SomeBean {

    @AutoInjectable
    private SomeInterface field1;

    @AutoInjectable
    private SomeOtherInterface field2;

    /**
     * Выполняет действия с внедренными зависимостями.
     *
     * @return результат работы зависимостей
     */
    public String foo() {
        return field1.doSomething() + field2.doSomeOther();
    }

    /**
     * Возвращает первую зависимость.
     *
     * @return экземпляр SomeInterface
     */
    public SomeInterface getField1() {
        return field1;
    }

    /**
     * Возвращает вторую зависимость.
     *
     * @return экземпляр SomeOtherInterface
     */
    public SomeOtherInterface getField2() {
        return field2;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public String toString() {
        return "SomeBean{" +
                "field1=" + field1 +
                ", field2=" + field2 +
                '}';
    }
}