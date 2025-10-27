package racingcar.ui;

import camp.nextstep.edu.missionutils.Console;
import racingcar.constant.ViewMessage;
import racingcar.domain.car.Car;
import racingcar.domain.car.Cars;
import racingcar.domain.input.Input;
import racingcar.domain.input.TryCount;

import java.util.stream.Collectors;

public class ConsoleView implements InputView, OutputView {

    @Override
    public Input readCarNames() {
        System.out.println(ViewMessage.INPUT_CAR_NAMES_MESSAGE);
        return new Input(Console.readLine());
    }

    @Override
    public TryCount readTryCount() {
        System.out.println(ViewMessage.INPUT_TRY_COUNT_MESSAGE);
        return new TryCount(Console.readLine());
    }

    @Override
    public void printRaceResult(Cars cars) {
        System.out.println(ViewMessage.RESULT_MESSAGE);
        for (Car car : cars.getCars()) {
            System.out.println(car.getName().getValue() + ViewMessage.NAME_POSITION_DELIMITER + 
                    ViewMessage.POSITION_SYMBOL.repeat(car.getPosition().getValue()));
        }
        System.out.println();
    }

    @Override
    public void printWinners(Cars cars) {
        String winnerNames = cars.findWinners().stream()
                .map(car -> car.getName().getValue())
                .collect(Collectors.joining(ViewMessage.WINNER_DELIMITER));
        System.out.println(ViewMessage.WINNER_MESSAGE + winnerNames);
    }
}
