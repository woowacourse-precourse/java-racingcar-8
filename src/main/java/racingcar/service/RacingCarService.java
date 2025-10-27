package racingcar.service;

import racingcar.domain.Cars;
import racingcar.view.OutputView;

public class RacingCarService {
    public void play(Cars cars, int roundNum, OutputView outputView) {
        for (int round = 1; round <= roundNum; round++) {
            cars.moveAll();
            outputView.printRoundResult(cars.getCars(), round);
        }
    }

    public void announceWinners(Cars cars, OutputView outputView) {
        outputView.printWinners(cars.findWinners());
    }
}
