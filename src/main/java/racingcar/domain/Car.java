package racingcar.domain;

public class Car {
    private final String name;
    private int position = 0;

    public Car(String name) {
        validateName(name); // 이름 입력 검증
        this.name = name;
    }

    public void move() {
        position++; // 랜덤 값이 4 이상일 경우에만 이동
    }

    public String getName() {
        return name;
    }

    public int getPosition() {
        return position;
    }

    private void validateName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("차 이름은 비어 있을 수 없습니다.");
        }
        if (name.length() > 5) {
            throw new IllegalArgumentException("차 이름은 5자 이하여야 합니다.");
        }
    }
}
