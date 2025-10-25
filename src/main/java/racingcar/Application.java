package racingcar;

import racingcar.controller.RacingGameController;
import racingcar.io.InputView;
import racingcar.io.OutputView;
import racingcar.io.ResultFormatter;
import racingcar.domain.MoveRule;
import racingcar.domain.WinnerResolver;
import racingcar.domain.generator.MissionNumberGenerator;
import racingcar.domain.generator.NumberGenerator;

public class Application {
    public static void main(String[] args) {
        InputView inputView = new InputView();
        OutputView outputView = new OutputView();
        ResultFormatter resultFormatter = new ResultFormatter();

        NumberGenerator numberGenerator = new MissionNumberGenerator();
        MoveRule moveRule = new MoveRule();
        WinnerResolver winnerResolver = new WinnerResolver();

        RacingGameController controller = new RacingGameController(
                inputView,
                outputView,
                resultFormatter,
                numberGenerator,
                moveRule,
                winnerResolver
        );

        controller.run();
    }
}
