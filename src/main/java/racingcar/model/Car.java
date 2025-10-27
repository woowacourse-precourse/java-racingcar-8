package racingcar.model;

import racingcar.utils.RandomNumberGenerator;

public class Car {

    private final String name;
    private int score;
    private int randomNumber;

    public Car(final String name) {
        validateCarName(name);
        this.name = name;
    }

    private void validateCarName(final String name) {
        if (name.isBlank()) {
            throw new IllegalArgumentException("Car name cannot be blank.");
        }

        if (name.length() > 5) {
            throw new IllegalArgumentException("Car name cannot be longer than 5 characters.");
        }
    }
}
