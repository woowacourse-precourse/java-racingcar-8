package racingcar.io.input;

import java.util.List;
import org.junit.platform.commons.util.StringUtils;

public class InputValidator {

    private InputValidator() {}

    public static void validateNames(List<String> names) {
        validateNameListIsNull(names);
        for (String n : names) {
            String trimmedName = n.trim();
            validateIsValidName(trimmedName);
        }
    }

    private static void validateNameListIsNull(List<String> names) {
        if (names == null || names.isEmpty())
            throw new IllegalArgumentException("입력된 이름이 없습니다.");
    }

    private static void validateIsValidName(String trimmedName) {
        if (trimmedName.isBlank() || trimmedName.length() > 5)
            throw new IllegalArgumentException("유효하지 않은 이름입니다. : " + trimmedName);
    }
}
