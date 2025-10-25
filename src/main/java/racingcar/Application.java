package racingcar;

import racingcar.controller.RacingGameController;
import racingcar.factory.CarFactory;
import racingcar.parser.CarNameParser;
import racingcar.strategy.RandomMoveStrategy;
import racingcar.view.InputView;
import racingcar.view.OutputView;

public class Application {
    public static void main(String[] args) {
        InputView inputView = new InputView();
        OutputView outputView = new OutputView();
        CarFactory carFactory = new CarFactory();
        CarNameParser carNameParser = new CarNameParser();
        RandomMoveStrategy moveStrategy = new RandomMoveStrategy();
        
        RacingGameController controller = new RacingGameController(inputView, outputView, carFactory, carNameParser, moveStrategy);
        
        controller.run();
    }
}
