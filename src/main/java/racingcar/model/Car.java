package racingcar.model;

import camp.nextstep.edu.missionutils.Randoms;
import racingcar.validator.NumberValidator;
import racingcar.validator.StringValidator;

import java.util.Objects;
import java.util.UUID;

import static racingcar.exception.RacingcarException.BLANK_CAR_NAME;
import static racingcar.exception.RacingcarException.TOO_LONG_CAR_NAME;

/**
 * 경주에 참여하는 자동차 객체다.
 */
public class Car {
    private static final int MAX_NAME_LENGTH = 5;

    private final String id;
    private final String name;

    private Car(String name) {
        validateName(name);
        this.name = name;
        this.id = UUID.randomUUID().toString();
    }

    /**
     * 이름을 기반으로 자동차 인스턴스를 생성한다.
     *
     * @param name 자동차 이름
     * @return 생성된 자동차
     */
    public static Car of(String name) {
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

    /**
     * 자동차 이름을 반환한다.
     *
     * @return 자동차 이름
     */
    public String getName() {
        return this.name;
    }

    /**
     * 자동차가 이동한 거리를 나타내기 위한 무작위 수를 생성한다.
     *
     * @return 자동차가 이동한 거리
     */
    public int move() {
        return Randoms.pickNumberInRange(0, 9);
    }
}
