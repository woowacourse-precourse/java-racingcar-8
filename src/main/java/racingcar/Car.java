package racingcar;

public class Car {
    private final String name;
    private int stateCount = 0;
    public Car(String name) {
        this.name = name;
    }

    public String getState() {
        return "-".repeat(this.stateCount);
    }

    public int getStateCount() {
        return this.stateCount;
    }

    public String getName() {
        return this.name;
    }

    public void move(int randomNumber) {
        if (randomNumber >= 4) {
            stateCount++;
        }
    }
}
