package racingcar.utils;

import java.util.List;

public class CarNameValidator {

    public static void validateCarNames(List<String> carNames) {
        if (carNames == null || carNames.isEmpty()) {
            throw new IllegalArgumentException("자동차 이름 입력이 비어 있습니다.");
        }

        if (carNames.size() < 2) {
            throw new IllegalArgumentException("자동차는 최소 2대 이상이어야 합니다.");
        }

        if (carNames.stream().anyMatch(String::isBlank)) {
            throw new IllegalArgumentException("자동차 이름에 공백 또는 빈 값이 포함되어 있습니다.");
        }

        for (String name : carNames) {
            if (name.length() > 5) {
                throw new IllegalArgumentException("자동차 이름은 5자 이하만 가능합니다: " + name);
            }
        }
    }
}
