package racingcar.domain;

import camp.nextstep.edu.missionutils.Randoms;
import java.util.Objects;
import racingcar.dto.CarStatusDto;

public class Car {
    private final String name;
    private int position = 0;

    public Car(String name) {
        validateFormat(name);
        this.name = name;
    }

    public void tryMove() {
        if ( Randoms.pickNumberInRange(0, 9) >= 4) {
            position ++;
        }
    }

    private void validateFormat(String name) {
        if (name.isBlank()) {
            throw new IllegalArgumentException();
        }
        if (name.length() > 5) {
            throw new IllegalArgumentException();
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

    public CarStatusDto getCarStatus() {
        return new CarStatusDto(name, position);
    }
}
