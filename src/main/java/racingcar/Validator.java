package racingcar;

import java.util.List;

public class Validator {
    public static void CarNameValidator (List<String> names) {
        for (int i = 0; i < names.size(); i++) {
            if (names.get(i).length() > 5) {
                throw new IllegalArgumentException("자동차 이름은 5자 이하만 가능합니다.");
            }

            if (names.get(i) == null || names.get(i).isEmpty()) {
                throw new IllegalArgumentException("자동차 이름은 공백이 불가능합니다.");
            }
        }
    }

    public static void AttemptCountValidator (int num) {
        if (num <= 0) {
            throw new IllegalArgumentException("시도할 횟수는 양수만 입력될 수 있습니다.");
        }
    }
}
