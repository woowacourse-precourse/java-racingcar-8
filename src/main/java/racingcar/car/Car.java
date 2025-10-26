package racingcar.car;

public class Car implements Comparable<Car> {

    public static final int START_POSITION = 0;
    private final String name;
    private int position;

    private Car(String name, int position) {
        validateCarName(name);
        this.name = name;
        this.position = position;
    }

    public static Car create(String name) {
        return new Car(name, START_POSITION);
    }

    private void validateCarName(String name) {
        if (name.isBlank() || name.length() > 5) {
            throw new IllegalArgumentException();
        }
    }

    public String getName() {
        return name;
    }

    public int getPosition() {
        return position;
    }

    public void move() {
        this.position++;
    }

    @Override
    public int compareTo(Car o) {
        return Integer.compare(o.position, this.position);
    }
}
