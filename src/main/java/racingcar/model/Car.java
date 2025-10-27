package racingcar.model;

public class Car {
    private static final int FORWARD_THRESHOLD = 4;
    private static final int NAME_MAX_LENGTH = 5;
    
    private final String name;
    private int position;
    
    public Car(String name) {
        validateName(name);
        this.name = name;
        this.position = 0;
    }
    
    private void validateName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("자동차 이름은 빈 문자열일 수 없습니다.");
        }
        if (name.length() > NAME_MAX_LENGTH) {
            throw new IllegalArgumentException("자동차 이름은 5자 이하만 가능합니다.");
        }
    }
    
    public void move(int randomValue) {
        if (randomValue >= FORWARD_THRESHOLD) {
            position++;
        }
    }
    
    public String getName() {
        return name;
    }
    
    public int getPosition() {
        return position;
    }
    
    public String getPositionDisplay() {
        return "-".repeat(position);
    }
}