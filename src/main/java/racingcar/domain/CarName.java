package racingcar.domain;

public class CarName {
    private static final int MAX_NAME_LENGTH = 5;
    private static final String EMPTY_NAME_ERROR = "자동차 이름은 비어있을 수 없습니다.";
    private static final String INVALID_NAME_LENGTH_ERROR = "자동차 이름은 5자 이하여야 합니다.";
    
    private final String name;
    
    public CarName(String name) {
        validateName(name);
        this.name = name.trim();
    }
    
    private void validateName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException(EMPTY_NAME_ERROR);
        }
        if (name.trim().length() > MAX_NAME_LENGTH) {
            throw new IllegalArgumentException(INVALID_NAME_LENGTH_ERROR);
        }
    }
    
    public String getName() {
        return name;
    }
    
    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        CarName carName = (CarName) obj;
        return name.equals(carName.name);
    }
    
    @Override
    public int hashCode() {
        return name.hashCode();
    }
    
    @Override
    public String toString() {
        return name;
    }
}
