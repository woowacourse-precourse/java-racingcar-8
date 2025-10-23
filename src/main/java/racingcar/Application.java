package racingcar;

import racingcar.domain.Cars;
import racingcar.domain.Round;
import racingcar.strategy.RandomMoveStrategy;
import racingcar.utils.CarFactory;
import racingcar.view.InputView;
import racingcar.view.OutputView;

public class Application {
    public static void main(String[] args) {
        CarFactory carFactory = new CarFactory();
        RandomMoveStrategy randomMoveStrategy = new RandomMoveStrategy();
        Cars cars = carFactory.generateCars(InputView.inputCarNames());
        Round round = new Round(InputView.inputRound());
        OutputView.printRacingResult();
        for (int i = 0; i < round.getCount(); i++) {
            cars.moveAll(randomMoveStrategy);
            OutputView.printRacingProgress(cars);
        }
        OutputView.printWinners(cars.getRaceWinners());
    }
}
