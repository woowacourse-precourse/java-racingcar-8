package racingcar.model;

import java.util.List;

public class Register {

    private static final int MAX_CAR_NAME_LENGTH = 5;
    private static final String CAR_NAME_BLANK = "자동차 이름을 입력해주세요.";
    private static final String CAR_NAME_TOO_LONG = "자동차 이름은 5자 이상으로 지정할 수 없습니다.";
    private static final String CAR_NAME_DUPLICATED = "자동차 이름은 중복으로 지정할 수 없습니다.";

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
        validateCarNameLength();
        validateDuplicateCarName();
    }

    private void validateCarNameBlank() {
        carNames.stream()
                .filter(String::isBlank)
                .findAny()
                .ifPresent(name -> {
                    throw new IllegalArgumentException(CAR_NAME_BLANK);
                });
    }

    private void validateCarNameLength() {
        carNames.stream()
                .filter(carName -> carName.length() > MAX_CAR_NAME_LENGTH)
                .findAny()
                .ifPresent(name -> {
                    throw new IllegalArgumentException(CAR_NAME_TOO_LONG);
                });
    }

    private void validateDuplicateCarName() {
        long distinctCount = carNames.stream().distinct().count();
        if (distinctCount != carNames.size()) {
            throw new IllegalArgumentException(CAR_NAME_DUPLICATED);
        }
    }
}
