package racingcar;

public class Car {

    private static final int BOUNDARY_NUMBER = 4;
    private static final String PROGRESS_BAR = "-";
    private final String name;
    private int position = 0;

    Car(String name) {
        this.name = name;
    }

    public void move(int randomNumber) {
        if (randomNumber >= BOUNDARY_NUMBER) {
            position++;
        }
    }

    public int getPosition() {
        return position;
    }

    public String getName() {
        return name;
    }

    @Override
    public String toString() {
        return String.format("%s : %s", name, PROGRESS_BAR.repeat(getPosition()));
    }
}
