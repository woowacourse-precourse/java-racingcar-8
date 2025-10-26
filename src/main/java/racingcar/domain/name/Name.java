package racingcar.domain.name;

import racingcar.constant.ErrorMessage;

public class Name {
    private static final int MIN_LENGTH = 1;
    private static final int MAX_LENGTH = 5;
    
    private final String value;
    
    public Name(String value) {
        validate(value);
        this.value = value;
    }
    
    private void validate(String value) {
        validateNotBlank(value);
        validateLength(value);
    }
    
    private void validateNotBlank(String value) {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException(ErrorMessage.EMPTY_NAME);
        }
    }
    
    private void validateLength(String value) {
        if (value.length() < MIN_LENGTH || value.length() > MAX_LENGTH) {
            throw new IllegalArgumentException(ErrorMessage.INVALID_NAME_LENGTH);
        }
    }
    
    public String getValue() {
        return value;
    }
    
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Name name = (Name) o;
        return value.equals(name.value);
    }
    
    @Override
    public int hashCode() {
        return value.hashCode();
    }
}