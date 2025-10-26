package racingcar.domain.input;

import racingcar.constant.ErrorMessage;

public class Input {
    private final String value;
    
    public Input(String value) {
        validate(value);
        this.value = value;
    }
    
    private void validate(String value) {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException(ErrorMessage.EMPTY_NAME);
        }
    }
    
    public String getValue() {
        return value;
    }
}

