package racingcar.domain;

import java.util.Arrays;
import java.util.List;

public class CarName {
    private static final int MAX_NAME_LENGTH = 5;
    private final String name;

    private CarName(String name) {
        this.name = name;
    }

    public static List<CarName> createListFromInput(String input) {
        return Arrays.stream(input.split(","))
                .map(String::trim)
                .map(CarName::from)
                .toList();
    }

    public static CarName from(String name) {
        validateName(name);
        return new CarName(name);
    }


    public String getName() {
        return name;
    }

    private static void validateName(String name) {
        validateNullName(name);
        validateBlankName(name);
        validateNameLength(name);
    }

    private static void validateNullName(String name) {
        if (name == null) {
            throw new IllegalArgumentException("자동차의 이름은 null 이 될 수 없습니다.");
        }
    }

    private static void validateBlankName(String name) {
        if (name.isEmpty()) {
            throw new IllegalArgumentException("자동차의 이름은 빈 문자열이 될 수 없습니다.");
        }
    }

    private static void validateNameLength(String name) {
        if (name.length() > MAX_NAME_LENGTH) {
            throw new IllegalArgumentException("자동차의 이름은 다섯 글자를 초과할 수 없습니다.");
        }
    }
}
