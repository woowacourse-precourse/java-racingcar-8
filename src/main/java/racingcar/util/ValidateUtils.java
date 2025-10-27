package racingcar.util;

import java.util.HashSet;
import java.util.List;

public class ValidateUtils {

    private static final int MAX_NAME_LENGTH = 5;
    private static final int MIN_NAME_LENGTH = 1;
    private static final int MAX_NUMBER = 100;
    private static final int MIN_NUMBER = 1;
    private static final String INPUT_EMPTY_ERROR = "[ERROR] 아무것도 입력하지 않으셨습니다.";
    private static final String INPUT_NAME_EMPTY_ERROR = "[ERROR] 자동차의 이름이 비어있습니다.";
    private static final String INVALID_INPUT_LENGTH_ERROR = "[ERROR] 자동차의 이름은 5글자 이하만 가능합니다.";
    private static final String DUPLICATE_NAME_ERROR = "[ERROR] 자동차 이름에 중복이 존재합니다.";
    private static final String INPUT_NUMBER_ERROR = "[ERROR] 1에서 100만 입력이 가능합니다.";

    public static void validateCarNames(List<String> carNames) {
        if (carNames == null || carNames.isEmpty()) {
            throw new IllegalArgumentException(INPUT_EMPTY_ERROR);
        }
        for (String carName : carNames) {
            if (carName == null || carName.isBlank()) {
                throw new IllegalArgumentException(INPUT_NAME_EMPTY_ERROR);
            }
            if (carName.length() < MIN_NAME_LENGTH || carName.length() > MAX_NAME_LENGTH) {
                throw new IllegalArgumentException(INVALID_INPUT_LENGTH_ERROR);
            }
        }
        if (carNames.size() != new HashSet<>(carNames).size()) {
            throw new IllegalArgumentException(DUPLICATE_NAME_ERROR);
        }
    }

    public static void validateTryNumber(int tryNumber) {
        if (tryNumber < MIN_NUMBER || tryNumber > MAX_NUMBER) {
            throw new IllegalArgumentException(INPUT_NUMBER_ERROR);
        }
    }
}
