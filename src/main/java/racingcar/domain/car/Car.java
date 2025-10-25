package racingcar.domain.car;

import racingcar.domain.common.NumberGenerator;
import racingcar.domain.game.MoveRule;

public class Car {
    private final String name;
    private int position;

    private Car(String name, int position) {
        this.name = name;
        this.position = position;
    }

    public static Car of(String name) {
        Car car = new Car(name, 0);

        return car;
    }

    public void tryMove(NumberGenerator numberGenerator, MoveRule moveRule) {
        int randomPick = numberGenerator.pick();

        if (moveRule.canMove(randomPick)) {
            position++;
        }
    }

    public String getName() {
        return name;
    }

    public int getPosition() {
        return position;
    }
}