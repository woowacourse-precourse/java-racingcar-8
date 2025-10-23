package racingcar.controller;

import racingcar.domain.Cars;
import racingcar.domain.Round;
import racingcar.strategy.RandomMoveStrategy;
import racingcar.utils.CarFactory;
import racingcar.view.InputView;
import racingcar.view.OutputView;

public class RacingController {

    public void run() {
        CarFactory carFactory = new CarFactory();
        Cars cars = carFactory.generateCars(InputView.inputCarNames());
        Round round = new Round(InputView.inputRound());

        race(cars, round);

        OutputView.printWinners(cars.getRaceWinners());
    }

    private void race(Cars cars, Round round) {
        RandomMoveStrategy randomMoveStrategy = new RandomMoveStrategy();

        OutputView.printRacingResult();
        for (int i = 0; i < round.getCount(); i++) {
            cars.moveAll(randomMoveStrategy);
            OutputView.printRacingProgress(cars);
        }
    }
}
