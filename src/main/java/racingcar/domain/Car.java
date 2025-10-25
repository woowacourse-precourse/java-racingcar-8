package racingcar.domain;

import java.util.Objects;

public class Car {
    // Constants

    // Fields
    private final String name;
    private final Engine engine;
    private int distance;

    // Public constructor
    public Car(String candidateName, Engine providedEngine) {
        validateName(candidateName);
        this.name = candidateName;
        this.engine = Objects.requireNonNull(providedEngine, "Engine은 null일 수 없습니다.");
        this.distance = 0;
    }

    // Public methods
    public String getName() {
        return name;
    }

    public Engine getEngine() {
        return engine;
    }

    public int getDistance() {
        return distance;
    }

    public String toResultString() {
        return name + " : " + "-".repeat(distance);
    }

    // TODO 이동 조건은 Engine 구현에 위임되어 있음. 향후 Rule 또는 전략 객체로 분리 가능성 고려
    public void move() {
        if (engine.isMovable()) {
            distance++;
        }
    }

    // Private methods
    private void validateName(String name) {
        if (name == null || name.trim().isEmpty() || name.length() > 5) {
            throw new IllegalArgumentException("자동차 이름은 1~5자 이내여야 합니다.");
        }
    }
}