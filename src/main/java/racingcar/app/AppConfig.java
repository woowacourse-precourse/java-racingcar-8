package racingcar.app;

import racingcar.controller.GameController;
import racingcar.domain.move.DefaultMovePolicy;
import racingcar.domain.move.MovePolicy;
import racingcar.domain.move.NumberGenerator;
import racingcar.domain.move.RandomNumberGenerator;
import racingcar.ui.ConsoleView;
import racingcar.ui.InputView;
import racingcar.ui.OutputView;

public class AppConfig {
    
    public GameController gameController() {
        return new GameController(inputView(), outputView(), movePolicy());
    }
    
    private InputView inputView() {
        return new ConsoleView();
    }
    
    private OutputView outputView() {
        return new ConsoleView();
    }
    
    private MovePolicy movePolicy() {
        return new DefaultMovePolicy(numberGenerator());
    }
    
    private NumberGenerator numberGenerator() {
        return new RandomNumberGenerator();
    }
}
