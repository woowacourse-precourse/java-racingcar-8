package racingcar.model;

import java.util.List;

public class Register {

    private static final int MIN_CAR_COUNT = 2;
    private static final int MAX_CAR_NAME_LENGTH = 5;
    private static final String CAR_NAME_BLANK = "자동차 이름을 입력해주세요.";
    private static final String CAR_NAME_TOO_LONG = "자동차 이름은 5자 이상으로 지정할 수 없습니다.";
    private static final String CAR_NAME_DUPLICATED = "자동차 이름은 중복으로 지정할 수 없습니다.";
    private static final String CAR_COUNT_TOO_FEW = "자동차는 최소 2대 이상이어야 합니다.";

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
        validateCarCount();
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

    private void validateCarCount() {
        if (carNames.size() < MIN_CAR_COUNT) {
            throw new IllegalArgumentException(CAR_COUNT_TOO_FEW);
        }
    }
}
