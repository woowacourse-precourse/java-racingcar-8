package racingcar;

import org.junit.platform.commons.util.StringUtils;

public record Name(String value) {
    public Name(final String value) {
        validate(value);
        this.value = value.trim();
    }

    private void validate(final String value) {
        if (StringUtils.isBlank(value)) {
            throw new IllegalArgumentException("이름은 1자 이상이어야 해요.");
        }
    }
}
