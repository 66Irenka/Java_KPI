package model;

import java.io.Serializable;

public class Human implements Serializable {

    private static final long serialVersionUID = 1L;

    private final String name;

    public Human(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    @Override
    public String toString() {
        return getClass().getSimpleName() + ": " + name;
    }
}