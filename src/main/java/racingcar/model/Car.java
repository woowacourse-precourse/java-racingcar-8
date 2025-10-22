package racingcar.model;

public class Car {
    private String name;
    private int winCount;

    public Car(String name, int winCount) {
        this.name = name;
        this.winCount = winCount;
    }

    public int getWinCount() {
        return winCount;
    }

    public String getName() {
        return name;
    }
}
