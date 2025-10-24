package racingcar;

import java.util.List;

public class Validator {
    public static void validateCarNameLength(List<String> parsedCarNames) {
        for (String carName : parsedCarNames) {
            if (carName.length() > 5) {
                throw new IllegalArgumentException("자동차 이름은 5자 이하로만 지정할 수 있습니다.");
            }
        }
    }
}
