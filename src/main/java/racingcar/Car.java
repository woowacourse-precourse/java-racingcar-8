package racingcar;

public class Car implements Comparable<Car>{
    private String name;
    private int position;

    private Car(String name, int position) {
        this.name = name;
        this.position = position;
    }

    public static Car create(String name) {
        return new Car(name, 0);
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
