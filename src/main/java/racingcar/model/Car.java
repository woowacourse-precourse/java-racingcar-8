package racingcar.model;

import camp.nextstep.edu.missionutils.Randoms;
import racingcar.validator.NumberValidator;
import racingcar.validator.StringValidator;

import java.util.Objects;
import java.util.UUID;

import static racingcar.exception.RacingcarException.BLANK_CAR_NAME;
import static racingcar.exception.RacingcarException.TOO_LONG_CAR_NAME;

public class Car {
    private static final int MAX_NAME_LENGTH = 5;

    private final String id;
    private final String name;

    private Car(String name) {
        validateName(name);
        this.name = name;
        this.id = UUID.randomUUID().toString();
    }

    public static Car of(String name) {
        validateName(name);
        return new Car(name);
    }

    private static void validateName(String name) throws IllegalArgumentException {
        StringValidator.requireNonBlank(name, BLANK_CAR_NAME.getMessage());
        NumberValidator.requireNotExceed(name.length(), MAX_NAME_LENGTH, TOO_LONG_CAR_NAME.getMessage());
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Car car = (Car) o;
        return Objects.equals(id, car.id);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(id);
    }

    public String getName() {
        return this.name;
    }

    public int move() {
        return Randoms.pickNumberInRange(0, 9);
    }
}
