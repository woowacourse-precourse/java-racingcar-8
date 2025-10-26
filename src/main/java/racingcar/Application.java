package racingcar;

import racingcar.domain.Car;
import racingcar.game.RacingGame;

import java.util.List;

import static racingcar.converter.InputConverter.convertInputToCar;
import static racingcar.converter.InputConverter.convertRoundInputToNumber;
import static racingcar.parser.InputParser.parseInput;
import static racingcar.view.InputView.getCarNames;
import static racingcar.view.InputView.getRounds;

public class Application {
    public static void main(String[] args) {
        // TODO: 프로그램 구현

        String carNameInput = getCarNames();
        List<String> carNameList = parseInput(carNameInput);
        List<Car> carList = convertInputToCar(carNameList);

        int rounds = convertRoundInputToNumber(getRounds());


        RacingGame racingGame = new RacingGame(rounds);
        racingGame.start(carList);
    }
}
