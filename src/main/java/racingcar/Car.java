package racingcar;

public class Car {
    private static final int MAX_NAME_LENGTH = 5;
    private static final int MIN_MOVE_VALUE = 4;
    
    private final String name;
    private int position;
    
    public Car(String name) {
        validateName(name);
        this.name = name;
        this.position = 0;
    }
    
    private void validateName(String name) {
        if (name == null || name.isEmpty()) {
            throw new IllegalArgumentException("자동차 이름은 비어있을 수 없습니다.");
        }
        if (name.length() > MAX_NAME_LENGTH) {
            throw new IllegalArgumentException("자동차 이름은 5자 이하여야 합니다.");
        }
    }
    
    public void move(int randomValue) {
        if (randomValue >= MIN_MOVE_VALUE) {
            position++;
        }
    }
    
    public String getName() {
        return name;
    }
    
    public int getPosition() {
        return position;
    }
}

