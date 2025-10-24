package racingcar.utils;

import racingcar.domain.Car;
import racingcar.domain.Delimiter;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.regex.Pattern;

public class Validator {

    private static final String ERR_EMPTY_INPUT = "공백은 입력이 불가 합니다.";
    private static final String ERR_NOT_NUMBER = "해당 입력은 숫자 여야합니다.";
    private static final String ERR_NEGATIVE_NUMBER = "해당 입력은 양수여야 합니다.";
    private static final String ERR_DUPLICATE_NAME = "차 이름은 중복 될 수 없습니다.";
    private static final String ERR_EMPTY_COLLECTIONS = "차 목록이 비어있습니다.";
    private static final String ERR_NAME_TOO_LONG = "자동차 이름이 너무 깁니다.";
    private static final int MAX_LEN = 5;

    private final Delimiter delimiter;

    public Validator(Delimiter delimiter) {
        this.delimiter = delimiter;
    }

    public void validateTryCount(String tryCountInput) {
        validateEmpty(tryCountInput);
        validatePositiveNumber(tryCountInput);
    }

    public void validateCarNames(String carNamesInput) {
        validateEmpty(carNamesInput);

        String[] carNames = splitCarNames(carNamesInput);

        Arrays.stream(carNames).forEach(carName -> {
            validateEmpty(carName);
            validateCarNameMaxLength(carName);
        });

        validateDuplicateNames(carNames);
    }

    private void validateEmpty(String inputLine) {
        if (inputLine.isEmpty() || inputLine.isBlank()) {
            throw new IllegalArgumentException(ERR_EMPTY_INPUT);
        }
    }

    private void validateCarNameMaxLength(String carNamesInput) {
        if (carNamesInput.length() > MAX_LEN) {
            throw new IllegalArgumentException(ERR_NAME_TOO_LONG);
        }
    }

    private void validatePositiveNumber(String tryCountInput) {
        int number;
        try {
            number = Integer.parseInt(tryCountInput);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(ERR_NOT_NUMBER);
        }

        if (number < 0) {
            throw new IllegalArgumentException(ERR_NEGATIVE_NUMBER);
        }
    }

    private void validateDuplicateNames(String[] carNames) {
        Set<String> nameSet = new HashSet<>();

        for (String carName : carNames) {
            if (!nameSet.add(carName)) {
                throw new IllegalArgumentException(ERR_DUPLICATE_NAME);
            }
        }
    }

    public void validateEmptyCollections(List<Car> cars) {
        if (cars == null || cars.isEmpty()) {
            throw new IllegalArgumentException(ERR_EMPTY_COLLECTIONS);
        }
    }

    private String[] splitCarNames(String carNamesInput) {
        if (carNamesInput.contains(delimiter.getValue())) {
            return carNamesInput.split(Pattern.quote(delimiter.getValue()));
        } else {
            return new String[]{carNamesInput};
        }
    }


}
