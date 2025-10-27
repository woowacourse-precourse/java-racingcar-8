package racingcar;

public class Car {
    private String name;
    private int distance;

    private Car(String name) {
        this.name = name;
        this.distance = 0;
    }

    private static void validateName(String name) {
        if (name == null || name.isBlank() || name.length() > 5) {
            throw new IllegalArgumentException("자동차 이름은 5자 이하만 가능합니다.");
        }
    }

    public String getName() {
        return name;
    }

    public int getDistance() {
        return distance;
    }

    public static Car create(String name) {
        validateName(name);
        return new Car(name);
    }

    public void moveOneBlock() {
        this.distance++;
    }
}
