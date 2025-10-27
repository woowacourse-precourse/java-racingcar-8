package racingcar.model;

public class Race {

    private final String[] carNames;
    private final int raceCount;

    public Race(String[] carNames, int raceCount) {
        this.carNames = carNames;
        this.raceCount = raceCount;
    }

    public int getRaceCount() {
        return raceCount;
    }

    public String[] getCarNames() {
        return carNames;
    }
}
