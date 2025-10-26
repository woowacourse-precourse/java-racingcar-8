package racingcar.validation;

import java.util.regex.Pattern;

public class Validator {

    private static final int MIN_CAR_COUNT = 2;
    private static final int MAX_NAME_LENGTH = 5;
    private static final String NAME_REGEX = "^[A-Za-z0-9]+$";

    public static void validateCarNames(String carNames) {
        //입력이 없거나 공백인 경우
        if (carNames == null || carNames.trim().isEmpty()) {
            throw new IllegalArgumentException();
        }

        String[] names = carNames.split(",");

        // 최소 2대 이상의 자동차
        if (names.length < MIN_CAR_COUNT) {
            throw new IllegalArgumentException();
        }

        for (String name : names) {
            validateSingleName(name.trim());
        }
    }

    public static void validateSingleName(String name) {
        // 개별 이름이 없거나 공백인 경우
        if (name.isEmpty()) {
            throw new IllegalArgumentException();
        }
        // 각 자동차 이름 5글자 이내
        if (name.length() > MAX_NAME_LENGTH) {
            throw new IllegalArgumentException();
        }
        // 이름이 영어 및 숫자로만 구성
        if (!Pattern.matches(NAME_REGEX,name)) {
            throw new IllegalArgumentException();
        }
    }
}
