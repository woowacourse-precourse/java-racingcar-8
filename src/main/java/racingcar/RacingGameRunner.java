package racingcar;

import java.util.List;
import racingcar.config.RacingGameConfig;
import racingcar.presentation.view.InputView;
import racingcar.presentation.view.OutputView;
import racingcar.model.GameResult;
import racingcar.model.RacingGame;

public class RacingGameRunner {

    public void run(){
        List<String> names = InputView.readNames();
        long repeat = InputView.readRepeat();

        RacingGame racingGame = RacingGameConfig.createRacingGame(repeat, names);
        GameResult result = racingGame.play();

        OutputView.renderResult(result);
    }
}
