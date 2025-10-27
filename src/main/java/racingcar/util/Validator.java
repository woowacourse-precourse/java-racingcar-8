package racingcar.util;

import java.util.Objects;

public class Validator {
    private static final int NAME_MAX_LEN = 5;
    private static final String MSG_VALIDATE_EMPTY = "값이 비어있습니다.";
    private static final String MSG_VALIDATE_LENGTH = "최대 5글자까지 입력할 수 있습니다";
    private static final String MSG_VALIDATE_LETTER_OR_DIGIT = "문자 또는 숫자만 입력 가능합니다.";
    private static final String MSG_VALIDATE_DIGIT = "숫자만 입력 가능합니다.";
    private Validator() {}

    public static void validateCarName(String value) {
        validateEmpty(value);
        validateLength(value);
        validateLetterOrDigit(value);
    }

    public static void validateTryNumber(String value) {
        validateEmpty(value);
        validateDigit(value);
    }

    public static void validateEmpty(String value) {
        if (Objects.isNull(value) || value.isBlank()) {
            throw new IllegalArgumentException(MSG_VALIDATE_EMPTY);
        }
    }

    public static void validateLength(String value) {
        if (value.length() > NAME_MAX_LEN) {
            throw new IllegalArgumentException(MSG_VALIDATE_LENGTH);
        }
    }

    public static void validateLetterOrDigit(String value) {
        if (!value.chars().allMatch(Character::isLetterOrDigit))
            throw new IllegalArgumentException(MSG_VALIDATE_LETTER_OR_DIGIT);
    }

    public static void validateDigit(String value) {
        if (!value.chars().allMatch(Character::isDigit))
            throw new IllegalArgumentException(MSG_VALIDATE_DIGIT);
    }
}
