package racingcar.model.vo;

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
        if (value.trim().length() > 5) {
            throw new IllegalArgumentException("이름은 5자 이하여야 해요.");
        }
    }
}
