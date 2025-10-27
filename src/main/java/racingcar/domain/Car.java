package racingcar.domain;

import camp.nextstep.edu.missionutils.Randoms;
import java.util.Objects;
import racingcar.dto.CarStatusDto;

public class Car {
    private static final int MAX_NAME_LENGTH = 5;
    private static final int MIN_RANDOMS_NUMBER = 0;
    private static final int MAX_RANDOMS_NUMBER = 9;
    private static final int MOVE_THRESHOLD = 4;

    private final String name;
    private int position = 0;

    public Car(String name) {
        validateFormat(name);
        this.name = name;
    }

    private void validateFormat(String name) {
        if (name.isBlank()) {
            throw new IllegalArgumentException();
        }
        if (name.length() > MAX_NAME_LENGTH) {
            throw new IllegalArgumentException();
        }
    }

    public void tryMove() {
        if (Randoms.pickNumberInRange(MIN_RANDOMS_NUMBER, MAX_RANDOMS_NUMBER) >= MOVE_THRESHOLD) {
            position++;
        }
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Car car)) {
            return false;
        }
        return Objects.equals(name, car.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name);
    }

    public String getName() {
        return name;
    }

    public int getPosition() {
        return position;
    }

    public CarStatusDto getCarStatus() {
        return new CarStatusDto(name, position);
    }
}
