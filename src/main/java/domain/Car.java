package domain;

import validator.CarValidator;

public class Car {

    private String name;
    private int moveCount;

    public Car(String name, int moveCount) {
        CarValidator.checkNameLength(name);
        this.name = name;
        this.moveCount = moveCount;
    }
}
