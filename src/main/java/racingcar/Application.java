package racingcar;

import java.util.Arrays;
import java.util.List;
import racingcar.common.InputSplitter;
import racingcar.domain.car.Car;
import racingcar.domain.car.Cars;
import racingcar.domain.racing.Racing;
import racingcar.view.InputView;
import racingcar.view.OutputView;

public class Application {

    public static void main(String[] args) {
        final String inputCarNames = InputView.readCarNames();
        final Integer inputRacingRound = InputView.readRacingRound();

        final List<Car> cars = Arrays.stream(InputSplitter.split(inputCarNames))
                .map(Car::new)
                .toList();
        final Racing racing = new Racing(new Cars(cars), inputRacingRound);

        racing.printRoundResult();
        OutputView.printWinners(racing.getWinners());
    }
}
