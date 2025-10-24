package racingcar;

import java.util.List;

public class Validator {
    public static void validateCarNames(List<String> parsedCarNames) {
        validateEmptyCarName(parsedCarNames);
        validateCarNameLength(parsedCarNames);
    }

    private static void validateEmptyCarName(List<String> input) {
        if (input.contains("")) {
            throw new IllegalArgumentException("빈 입력 또는 공백으로 된 이름은 사용할 수 없습니다.");
        }
    }

    private static void validateCarNameLength(List<String> parsedCarNames) {
        for (String carName : parsedCarNames) {
            if (carName.length() > 5) {
                throw new IllegalArgumentException("자동차 이름은 5자 이하로만 지정할 수 있습니다.");
            }
        }
    }
}
