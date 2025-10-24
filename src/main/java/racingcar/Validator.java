package racingcar;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.regex.Pattern;

public class Validator {
    // 숫자, 영문자, 완성형 한글만 허용
    private static final Pattern CAR_NAME_PATTERN = Pattern.compile("^[0-9a-zA-Z가-힣]+$");
    private static final String ATTEMPT_COUNT_PATTERN = "^([1-9]|10)$";

    public static void validateCarNames(List<String> parsedCarNames) {
        validateCarNameQty(parsedCarNames);
        validateEmptyCarName(parsedCarNames);
        validateCarNameLength(parsedCarNames);
        validateUsedChars(parsedCarNames);
        validateOverlap(parsedCarNames);
    }

    private static void validateCarNameQty(List<String> input) {
        if (input.size() < 2 || input.size() > 10) {
            throw new IllegalArgumentException("경주할 자동차를 2대 이상 입력해주세요.(최대 10대)");
        }
    }

    private static void validateEmptyCarName(List<String> input) {
        if (input.contains("")) {
            throw new IllegalArgumentException("빈 입력 또는 공백으로 된 이름은 사용할 수 없습니다.");
        }
    }

    private static void validateCarNameLength(List<String> input) {
        for (String carName : input) {
            if (carName.length() > 5) {
                throw new IllegalArgumentException("자동차 이름은 5자 이하로만 지정할 수 있습니다.");
            }
        }
    }

    private static void validateUsedChars(List<String> input) {
        for (String carName : input) {
            if (!CAR_NAME_PATTERN.matcher(carName).matches()) {
                throw new IllegalArgumentException("자동차 이름에는 영문자, 완성형 한글, 숫자만 사용 가능합니다.");
            }
        }
    }

    private static void validateOverlap(List<String> input) {
        Set<String> carNameSet = new HashSet<>(input);
        if (input.size() != carNameSet.size()) {
            throw new IllegalArgumentException("자동차 이름은 중복되게 입력할 수 없습니다.");
        }
    }

    public static void validateAttemptCount(String attemptCount) {
        if (!attemptCount.matches(ATTEMPT_COUNT_PATTERN)) {
            throw new IllegalArgumentException("시도할 횟수는 10 이하의 자연수만 입력 가능합니다.");
        }
    }
}
