package racingcar.domain.car;

public class Car {
    private static final int DEFAULT_POSITION = 0;
    private static final int MOVE_THRESHOLD = 4;

    private final String name;
    private int position;

    private Car(String name) {
        this.name = name;
        this.position = DEFAULT_POSITION;
    }

    public static Car of(String rawName) {
        String normalized = CarNameValidator.normalize(rawName);
        CarNameValidator.validate(normalized);
        return new Car(normalized);
    }

    public String getName() {
        return name;
    }

    public int getPosition() {
        return position;
    }

    public void move(int condition) {
        if (condition >= MOVE_THRESHOLD) {
            position++;
        }
    }
}
