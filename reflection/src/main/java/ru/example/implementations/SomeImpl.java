package ru.example.implementations;

import ru.example.interfaces.SomeInterface;

/**
 * Первая реализация интерфейса SomeInterface.
 *
 * @author Student Name
 * @version 1.0
 */
public class SomeImpl implements SomeInterface {

    /**
     * {@inheritDoc}
     */
    @Override
    public String doSomething() {
        return "A";
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public String toString() {
        return "SomeImpl{}";
    }
}