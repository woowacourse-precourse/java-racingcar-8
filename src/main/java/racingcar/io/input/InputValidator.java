package racingcar.io.input;

import java.util.List;

public class InputValidator {

    public static final int VALID_TRY = 1;

    private InputValidator() {}

    public static void validateNames(List<String> names) {
        validateNameListIsNullOrEmpty(names);
        for (String n : names) {
            String trimmedName = n.trim();
            validateIsValidName(trimmedName);
        }
    }

    public static int validateTries(String raw) {
        validateTriesIsNullOrEmpty(raw);
        try {
            int v = Integer.parseInt(raw.trim());
            validateTriesIsValid(v);
            return v;
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("시도 횟수는 숫자여야 합니다.");
        }
    }

    private static void validateNameListIsNullOrEmpty(List<String> names) {
        if (names == null || names.isEmpty())
            throw new IllegalArgumentException("입력된 이름이 없습니다.");
    }

    private static void validateIsValidName(String trimmedName) {
        if (trimmedName.isBlank() || trimmedName.length() > 5)
            throw new IllegalArgumentException("유효하지 않은 이름입니다. : " + trimmedName);
    }

    private static void validateTriesIsNullOrEmpty(String raw) {
        if (raw == null || raw.trim().isEmpty())
            throw new IllegalArgumentException("시도 횟수가 입력되지 않았습니다.");
    }

    private static void validateTriesIsValid(int v) {
        if (v < VALID_TRY)
            throw new IllegalArgumentException("시도 횟수는 " + VALID_TRY + "회 이상이어야 합니다.");
    }
}
