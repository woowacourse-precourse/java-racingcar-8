package racingcar;

import racingcar.controller.RacingGameController;
import racingcar.model.generator.NumberGenerator;
import racingcar.model.generator.RandomNumberGenerator;
import racingcar.model.rule.MoveRule;
import racingcar.model.rule.RandomMoveRule;
import racingcar.view.InputView;
import racingcar.view.OutputView;

public class Application {
    public static void main(String[] args) {
        // TODO: 프로그램 구현
        RacingGameController racingGameController = new RacingGameController(inputView(), outputView(), moveRule());
        racingGameController.run();
    }

    private static InputView inputView() {
        return new InputView();
    }

    private static OutputView outputView() {
        return new OutputView();
    }

    private static MoveRule moveRule() {
        return new RandomMoveRule(numberGenerator());
    }

    private static NumberGenerator numberGenerator() {
        return new RandomNumberGenerator();
    }
}
