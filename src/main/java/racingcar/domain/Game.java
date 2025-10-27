package racingcar.domain;

public class Game {
    private final int finalRaceCount;
    private int currentRaceCount;

    public Game(int finalRaceCount) {
        this.finalRaceCount = finalRaceCount;
    }

    public void setCurrentRaceCount() {
        currentRaceCount++;
    }

    public boolean isNotGameOver() {
        return finalRaceCount != currentRaceCount;
    }


}
