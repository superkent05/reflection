package ru.example.implementations;

import ru.example.interfaces.SomeInterface;

/**
 * Вторая реализация интерфейса SomeInterface.
 *
 * @author Student Name
 * @version 1.0
 */
public class OtherImpl implements SomeInterface {

    /**
     * {@inheritDoc}
     */
    @Override
    public String doSomething() {
        return "B";
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public String toString() {
        return "OtherImpl{}";
    }
}