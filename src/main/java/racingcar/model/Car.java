package racingcar.model;

public class Car {
    private final String name;
    private int position;

    private Car(String name) {
        validateName(name);
        this.name = name;
        this.position = 0;
    }

    public static Car createCar(String name) {
        return new Car(name);
    }

    public void move(int randomValue) {
        if (randomValue >= 4) {
            position++;
        }
    }

    public String getName() {
        return name;
    }

    public int getPosition() {
        return position;
    }

    void validateName(String name) {
        if (name == null || name.isEmpty()) {
            throw new IllegalArgumentException("name is empty");
        }
        if (name.length() > 5) {
            throw new IllegalArgumentException("name is too long");
        }
    }

}
