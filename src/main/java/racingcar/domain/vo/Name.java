package racingcar.domain.vo;

import java.util.regex.Pattern;

public final class Name {
    private static final int MAX_LENGTH = 5;
    private static final Pattern ALLOWED = Pattern.compile("^[a-zA-Z ]+$");

    private final String value;

    public Name(String value) {
        String trimName = value.trim();
        if (trimName.isEmpty()) {
            throw new IllegalArgumentException("입력이 비었습니다.");
        }
        if (!ALLOWED.matcher(value).matches()) {
            throw new IllegalArgumentException("이름은 영문과 공백만 사용할 수 있습니다.");
        }
        if (value.length() > MAX_LENGTH) {
            throw new IllegalArgumentException("이름은 5자 이하여야 합니다.");
        }
        this.value = trimName;
    }

    public String getValue() {
        return value;
    }
}
