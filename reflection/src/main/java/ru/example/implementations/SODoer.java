package ru.example.implementations;

import ru.example.interfaces.SomeOtherInterface;

/**
 * Реализация интерфейса SomeOtherInterface.
 *
 * @author Student Name
 * @version 1.0
 */
public class SODoer implements SomeOtherInterface {

    /**
     * {@inheritDoc}
     */
    @Override
    public String doSomeOther() {
        return "C";
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public String toString() {
        return "SODoer{}";
    }
}