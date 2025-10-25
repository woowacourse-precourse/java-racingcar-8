package racingcar.domain;

import static racingcar.constant.ErrorMessage.INVALID_CAR_NAME_EMPTY;

import racingcar.util.StringUtils;

public class Car {

    private final String name;

    private Car(String name) {
        this.name = name;
    }

    public static Car of(String name){
        validateNotBlank(name);
        return new Car(name);
    }

    private static void validateNotBlank(String name){
        if (StringUtils.isBlank(name)){
            throw new IllegalArgumentException(INVALID_CAR_NAME_EMPTY.getMessage());
        }
    }
}
