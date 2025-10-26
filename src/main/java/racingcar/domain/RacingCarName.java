package racingcar.domain;

import static racingcar.constants.ExceptionMessage.CAR_NAME_CANNOT_BE_EMPTY;
import static racingcar.constants.ExceptionMessage.INVALID_CAR_NAME_FORMAT;
import static racingcar.constants.ExceptionMessage.INVALID_CAR_NAME_LENGTH;

import java.util.Objects;
import java.util.regex.Pattern;

public class RacingCarName {
    private static final int MIN_NAME_LENGTH = 1;
    private static final int MAX_NAME_LENGTH = 5;
    private static final Pattern VALIDATE_FORMAT_REGEX = Pattern.compile("^[가-힣a-zA-Z0-9\\s]+$");
    private final String name;

    private RacingCarName(String name) {
        validateIsNullOrBlank(name);
        name = name.trim();
        validateLength(name);
        validateFormat(name);
        this.name = name;
    }

    public static RacingCarName from(String name) {
        return new RacingCarName(name);
    }

    private void validateIsNullOrBlank(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException(CAR_NAME_CANNOT_BE_EMPTY.getMessage());
        }
    }

    private void validateLength(String name) {
        int length = name.length();
        if (length < MIN_NAME_LENGTH || length > MAX_NAME_LENGTH) {
            throw new IllegalArgumentException(INVALID_CAR_NAME_LENGTH.getMessage(MIN_NAME_LENGTH, MAX_NAME_LENGTH));
        }
    }

    private void validateFormat(String name) {
        if (!VALIDATE_FORMAT_REGEX.matcher(name).matches()) {
            throw new IllegalArgumentException(INVALID_CAR_NAME_FORMAT.getMessage());
        }
    }

    @Override
    public String toString() {
        return name;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        RacingCarName that = (RacingCarName) o;
        return Objects.equals(name, that.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name);
    }
}
