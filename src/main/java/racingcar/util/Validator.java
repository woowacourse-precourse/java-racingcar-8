package racingcar.util;

import java.util.List;

public class Validator {

    public static void validateCarNames(List<String> names) {

        if (names == null || names.isEmpty()) {
            throw new IllegalArgumentException("car names can not be empty.");
        }

        for (String name : names) {
            validateCarName(name);
        }
    }

    public static void validateRoundCount(int input) {
        if (input <= 0) {
            throw new IllegalArgumentException("round count can not be less than 1");
        }
    }

    private static void validateCarName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("car name can not be empty");
        }
        if (name.length() > 5) {
            throw new IllegalArgumentException("car name is too long");
        }
    }
}