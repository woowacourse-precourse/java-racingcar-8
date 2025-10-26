package racingcar.model;

public class Car {
    private final String name;
    private int distance;

    Car(String name) {
        validate(name);
        this.name = name;
        this.distance = 0;
    }

    public String getName() {
        return name;
    }

    private void validate(String name) {
        if (name.length() > 5 || name.isEmpty()) {
            throw new IllegalArgumentException("이름은 1~5자까지");
        }
    }

    public void moveOrPause(NumberGenerator numberGenerator) {
        int number = numberGenerator.pickNumber();
        if (number >= 4) {
            distance++;
        }
    }

    public int getDistance() {
        return distance;
    }
}
