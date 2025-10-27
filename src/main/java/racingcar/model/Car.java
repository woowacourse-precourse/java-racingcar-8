package racingcar.model;

import java.math.BigInteger;
import racingcar.model.dto.CarSnapshot;

public class Car {
    private static final BigInteger SPEED = BigInteger.ONE;

    private final CarName carName;
    private CarPosition position;

    public Car(CarName carName) {
        validateCarName(carName);
        this.carName = carName;
        this.position = new CarPosition();
    }

    public void move() {
        BigInteger currentPosition = position.position();
        this.position = new CarPosition(currentPosition.add(SPEED));
    }

    public CarSnapshot getSnapshot() {
        return new CarSnapshot(carName.name(), position.position());
    }

    private void validateCarName(CarName carName) {
        if (carName == null) {
            throw new IllegalArgumentException("자동차 이름은 필수 입니다.");
        }
    }
}
