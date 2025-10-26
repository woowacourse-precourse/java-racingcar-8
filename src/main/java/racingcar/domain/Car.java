package racingcar.domain;

import racingcar.strategy.MoveStrategy;

public class Car {
    private final String name;
    private int position;

    public Car(String name) {
        this.name = name;
        this.position = 0;
    }

    public void move(MoveStrategy strategy) {
        int randomValue = strategy.generateRandomNumber();
        if (strategy.shouldMove(randomValue)) {
            position++;
        }
    }

    public String getName() {
        return name;
    }

    public int getPosition() {
        return position;
    }

    public String getPositionDisplay() {
        String result = "";
        for (int i = 0; i < position; i++) {
            result += "-";
        }
        return result;
    }
}

