package racingcar;

import java.util.List;

public class RacingGame {

    public void start() {
        List<String> carNames = getCarNames();

        int tryCount = getTryCount();

        initializeCars(carNames);

        for (int i = 0; i < tryCount; i++) {
            playRound();
        }

        printWinners();
    }

    private List<String> getCarNames() {
        return null;
    }

    private int getTryCount() {
        return 0;
    }

    private void initializeCars(List<String> carNames) {
    }

    private void playRound() {
    }

    private void printWinners() {
    }
}
