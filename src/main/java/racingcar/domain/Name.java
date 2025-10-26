package racingcar.domain;

public class Name {
    private static final int MAX_NAME_LENGTH = 5;
    private static final String INVALID_NAME_LENGTH_MESSAGE = "자동차 이름은 5자 이하여야 합니다.";
    private static final String EMPTY_NAME_MESSAGE = "자동차 이름은 공백일 수 없습니다.";

    private String value;

    public Name(String value) {
        validateAndInitialize(value);
    }
    
    private void validateAndInitialize(String value) {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException(EMPTY_NAME_MESSAGE);
        }
        
        String trimmedValue = value.trim();
        if (trimmedValue.length() > MAX_NAME_LENGTH) {
            throw new IllegalArgumentException(INVALID_NAME_LENGTH_MESSAGE);
        }
        
        this.value = trimmedValue;
    }

    @Override
    public String toString() {
        return value;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Name name = (Name) obj;
        return value.equals(name.value);
    }
    
    @Override
    public int hashCode() {
        return value.hashCode();
    }
}