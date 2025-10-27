package racingcar.validator;

import java.util.List;

public class CommonValidator {
    public static <T> void requireNonNull(T object, String errorMessage) {
        if (object == null) {
            throw new IllegalArgumentException(errorMessage);
        }
    }

    public static <T> void requireNonEmptyList(List<T> list, String errorMessage) {
        if (list == null || list.isEmpty()) {
            throw new IllegalArgumentException(errorMessage);
        }
    }
}
