package racingcar.model;

import java.util.Objects;
import racingcar.util.CarNameValidator;

public record CarName(String value) {
    private static final int NAME_MAX_LEN = 5;

    public CarName {
        CarNameValidator.validateCarName(value);
    }
}
