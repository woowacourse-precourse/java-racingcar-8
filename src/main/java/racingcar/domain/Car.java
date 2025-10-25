package racingcar.domain;

public class Car {
    private static final int MAX_NAME_LENGTH = 5;
    
    private final String name;
    private Position position;

    public Car(String name) {
        validateName(name);
        this.name = name;
        this.position = new Position(0);
    }

    private void validateName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("자동차 이름은 비어있을 수 없습니다.");
        }
        if (name.length() > MAX_NAME_LENGTH) {
            throw new IllegalArgumentException("자동차 이름은 5자 이하여야 합니다.");
        }
    }

    public void move(int randomValue) {
        if (shouldMove(randomValue)) {
            position = position.move();
        }
    }

    private boolean shouldMove(int randomValue) {
        return randomValue >= 4;
    }

    public String getName() {
        return name;
    }

    public Position getPosition() {
        return position;
    }

    public String getDisplayString() {
        return name + " : " + position.getDisplayString();
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Car car = (Car) obj;
        return name.equals(car.name);
    }

    @Override
    public int hashCode() {
        return name.hashCode();
    }

    @Override
    public String toString() {
        return "Car{" + "name='" + name + '\'' + ", position=" + position + '}';
    }
}
