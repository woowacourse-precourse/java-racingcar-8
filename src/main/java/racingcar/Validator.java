package racingcar;

import java.util.List;
import java.util.regex.Pattern;

public class Validator {
    //숫자, 영문자, 완성형 한글만 허용
    private static final Pattern CAR_NAME_PATTERN = Pattern.compile("^[0-9a-zA-Z가-힣]+$");

    public static void validateCarNames(List<String> parsedCarNames) {
        validateEmptyCarName(parsedCarNames);
        validateCarNameLength(parsedCarNames);
        validateUsedChars(parsedCarNames);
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

    private static void validateUsedChars(List<String> parsedCarNames) {
        for (String carName : parsedCarNames) {
            if (!CAR_NAME_PATTERN.matcher(carName).matches()) {
                throw new IllegalArgumentException("자동차 이름에는 영문자, 완성형 한글, 숫자만 사용 가능합니다.");
            }
        }
    }
}
