package racingcar.domain;

public class RaceCar {
    private static final int MOVE_THRESHOLD = 4;
    private String car;
    private int position;

    public RaceCar(String car, int position) {
        this.car = car;
        this.position = position;
    }

    public String getCar() {
        return car;
    }

    public int getPosition() {
        return position;
    }

    public void move(int randomNumber) {
        if (randomNumber >= MOVE_THRESHOLD) {
            this.position++;
        }
    }

    @Override
    public String toString() {
        return car + " : " + "-".repeat(position);
    }
}
