package racingcar.domain;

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

    private void validateFormat(String name) {
        if (!VALIDATE_FORMAT_REGEX.matcher(name).matches()) {
            throw new IllegalArgumentException("이름은 한글, 영어, 숫자, 공백만 포함 가능합니다");
        }
    }

    private void validateIsNullOrBlank(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("자동차 이름은 공백이 될 수 없습니다");
        }
    }

    private void validateLength(String name) {
        int length = name.length();
        if (length < MIN_NAME_LENGTH || length > MAX_NAME_LENGTH) {
            throw new IllegalArgumentException("자동차 이름은 1자 이상, 5자 이하여야 합니다.");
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
