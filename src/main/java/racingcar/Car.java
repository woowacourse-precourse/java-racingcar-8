package racingcar;

public class Car {
    private static final int STOP_THRESHOLD = 3;

    private String name;
    private int position;

    public Car(String name) {
        this.name = name;
        this.position = 0;
    }

    public void move(int number) {
        if (number > STOP_THRESHOLD) {
            this.position += 1;
        }
    }

    public String name() {
        return this.name;
    }

    public int position() {
        return this.position;
    }

    public CarDto toDto() {
        return new CarDto(this.name, this.position);
    }

    public boolean isWinner(int maxPosition) {
        return (this.position == maxPosition);
    }
}
