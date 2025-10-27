package racingcar.domain;

public class Car {
    private static final int NAME_MAX_LEN = 5;

    private final String name;
    private int position = 0;

    public Car(String name) {
        if (name == null) {
            throw new IllegalArgumentException("자동차 이름이 null 입니다.");
        }
        String trimmed = name.trim();
        if (trimmed.isEmpty()) {
            throw new IllegalArgumentException("자동차 이름이 비어 있습니다.");
        }
        if (trimmed.length() > NAME_MAX_LEN) {
            throw new IllegalArgumentException("자동차 이름은 최대 5자까지 가능합니다: " + trimmed);
        }
        this.name = trimmed;
    }

    public String getName() {
        return name;
    }

    public int getPosition() {
        return position;
    }

    public void moveIf(MoveStrategy strategy) {
        if (strategy.movable()) {
            position++;
        }
    }
}