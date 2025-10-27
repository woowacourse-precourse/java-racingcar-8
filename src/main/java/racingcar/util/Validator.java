package racingcar.util;

import java.util.HashSet;
import java.util.List;
import racingcar.util.exception.ValidatorException;

public class Validator {

    private static final int MAX_NAME_LENGTH = 5;

    private Validator() {
    }

    public static void validateName(String name) {
        if (name == null || name.isBlank()) {
            throw new ValidatorException("이름은 최소 1자 이상이어야 합니다.");
        }
        if (name.length() > MAX_NAME_LENGTH) {
            throw new ValidatorException("이름은 최대 5자입니다.");
        }
    }

    public static void validateNames(List<String> names) {
        if (names == null || names.isEmpty() || names.size() < 2) {
            throw new ValidatorException("경기를 위해 최소 2개의 자동차를 입력해주세요.");
        }
        if (new HashSet<>(names).size() != names.size()) {
            throw new ValidatorException("중복된 이름을 사용할 수 없습니다.");
        }
    }

    public static void validateStrategy(Object strategy) {
        if (strategy == null) {
            throw new ValidatorException("이동 전략이 누락되었습니다.");
        }
    }

    public static void validateRounds(int rounds) {
        if (rounds < 1) {
            throw new ValidatorException("시도 횟수는 1 이상이어야 합니다.");
        }
    }
}
