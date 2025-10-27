package racingcar;

import racingcar.application.CarNameParser;
import racingcar.application.GameMaster;
import racingcar.application.RoundParser;
import racingcar.domain.number.NumberGenerator;
import racingcar.domain.number.RandomNumberGenerator;
import racingcar.ui.InputView;
import racingcar.ui.OutputView;

public class Application {

    public static void main(String[] args) {
        CarNameParser carNameParser = new CarNameParser();
        RoundParser roundParser = new RoundParser();

        InputView inputView = new InputView();
        OutputView outputView = new OutputView();

        NumberGenerator numberGenerator = new RandomNumberGenerator();

        GameMaster gameMaster = new GameMaster(carNameParser, roundParser, inputView, outputView, numberGenerator);
        gameMaster.run();
    }
}
