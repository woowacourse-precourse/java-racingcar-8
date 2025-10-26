package racingcar.model;

import java.util.List;

public class Register {

    private static final String CAR_NAME_BLANK = "자동차 이름을 입력해주세요.";

    private final List<String> carNames;

    public Register(List<String> carNames) {
        this.carNames = carNames;
        validateCarNames();
    }

    public List<Car> createCars() {
        return carNames.stream()
                .map(Car::new)
                .toList();
    }

    private void validateCarNames() {
        validateCarNameBlank();
    }

    private void validateCarNameBlank() {
        carNames.stream()
                .filter(String::isBlank)
                .findAny()
                .ifPresent(name -> {
                    throw new IllegalArgumentException(CAR_NAME_BLANK);
                });
    }
}
