package racingcar.model;

import racingcar.util.Validator;

public record CarName(String value) {

    public CarName {
        Validator.validateCarName(value);
    }
}
