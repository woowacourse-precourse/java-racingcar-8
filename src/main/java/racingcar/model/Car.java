package racingcar.model;

import racingcar.validator.CarValidators;

public class Car {
    private final String name;
    private int score;

    public Car(Builder builder) {
        this.name = builder.name;
        this.score = builder.score;
    }

    public static class Builder {
        private String name;
        private int score;

        public Builder name(String name) {
            if (CarValidators.checkName(name) && CarValidators.checkOverLength(name)) {
                this.name = name;
                this.score = 0;
            }
            return this;
        }

        public Car build() {
            return new Car(this);
        }
    }

    public String getName() {
        return name;
    }

    public int getScore() {
        return score;
    }

    public void move() {
        score++;
    }
}
