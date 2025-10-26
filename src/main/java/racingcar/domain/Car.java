package racingcar.domain;

import camp.nextstep.edu.missionutils.Randoms;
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

    public CarStatusDto getCarStatus() {
        return new CarStatusDto(name, position);
    }
}
