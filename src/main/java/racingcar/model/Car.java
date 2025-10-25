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
    public void winGame() {
        winCount++;
    }
    public String getName() {
        return name;
    }

    @Override
    public String toString() {
        StringBuilder winStickBuilder = new StringBuilder();
        for (int i = 0; i < winCount; i++) {
            winStickBuilder.append("-");
        }
        return name + " : " + winStickBuilder;
    }
}
