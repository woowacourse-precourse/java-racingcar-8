package racingcar.domain;

import java.util.Arrays;
import java.util.List;

public class CarName {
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
        validateNameLength(name);
        return new CarName(name);
    }


    public String getName() {
        return name;
    }

    private static void validateNameLength(String name) {
        if (name.length() > 5) {
            throw new IllegalArgumentException("자동차의 이름은 다섯 글자를 초과할 수 없습니다.");
        }
    }
}
