package racingcar.validate;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class NameValidate {
    private static final String VALID_PATTERN = "^[a-zA-Z0-9,가-힣]+$";

    private NameValidate() {}

    public static String name(String car) {
        car = car.trim();
        if (car.length() > 5) {
            throw new IllegalArgumentException("자동차의 이름은 5자 이하만 가능합니다.");
        }
        return car;
    }

    public static void uniqueCheck(List<String> cars) {
        Set<String> unique = new HashSet<>(cars);
        if (unique.size() != cars.size()) {
            throw new IllegalArgumentException("자동차의 이름은 중복될 수 없습니다.");
        }
    }

    public static void validateEmptySpace(String input) {
        if (input == null || input.trim().isEmpty()) {
            throw new IllegalArgumentException("공백이 포함되었습니다.");
        }
    }

    public static void validateCharacters(String input) {
        if (!input.matches(VALID_PATTERN)) {
            throw new IllegalArgumentException("자동차 이름은 한글, 영어, 숫자, 쉼표(,)만 사용할 수 있습니다.");
        }
    }
}
