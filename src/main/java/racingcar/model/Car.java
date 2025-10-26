package racingcar.model;

import racingcar.common.policy.MovePolicy;
import racingcar.snapshot.CarStatus;

public class Car {
    private final CarName name;
    private int position;

    public Car(final CarName name) {
        this.name = name;
        this.position = 0;
    }

    public String name() {
        return name.toString();
    }

    public final CarStatus getCarStatus() {
        return new CarStatus(name.toString(), position);
    }

    public void run(MovePolicy movePolicy) {
        if (movePolicy.movable()) {
            this.position++;
        }
    }
}
