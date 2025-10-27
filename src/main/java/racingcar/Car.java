package racingcar;

public class Car {
    private final String name;
    private int progress = 0;

    public Car(String name) {
        this.name = name;
    }

    public void advanceStep() {
        progress++;
    }

    public String getName() {
        return name;
    }

    public int getProgress() {
        return progress;
    }
}
