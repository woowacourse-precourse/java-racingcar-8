package racingcar.domain;

import racingcar.view.OutputView;

public class RaceGame {
    private final Cars cars;
    private final int tryCount;

    public RaceGame(Cars cars, int tryCount) {
        this.cars = cars;
        this.tryCount = tryCount;
    }

    public void startRace(OutputView outputView) {
        System.out.println("\n실행 결과");
        for (int i = 0; i < tryCount; i++) {
            cars.moveCars();
            outputView.printCurrentPositions(cars.getCars());
        }
        outputView.printWinners(cars.getWinners());
    }
}
