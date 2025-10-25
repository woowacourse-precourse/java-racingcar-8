package racingcar;

import java.util.ArrayList;
import java.util.List;

public class Validator {
    public static List<String> validateCarNames(String carNames) {
        validateEmptyOrNull(carNames);

        return new ArrayList<>();
    }

    private static void validateEmptyOrNull(String carNames) {
        if (carNames == null || carNames.isBlank()) {
            throw new IllegalArgumentException("값을 입력해주세요.");
        }
    }
}
