package racingcar.model;

import racingcar.util.Validator;

public record CarName(String value) {
    private static final int NAME_MAX_LEN = 5;

    public CarName {
        Validator.validateCarName(value);
    }
}
