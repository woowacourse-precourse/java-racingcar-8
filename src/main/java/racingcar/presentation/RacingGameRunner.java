package racingcar.presentation;

import java.util.List;
import racingcar.presentation.view.InputView;
import racingcar.racinggame.GameResult;
import racingcar.racinggame.RacingGame;
import racingcar.racinggame.RacingGameFactory;

public class RacingGameRunner {

    public void run(){
        List<String> names = InputView.readNames();
        long repeat = InputView.readRepeat();

        RacingGame racingGame = RacingGameFactory.createRacingGame(repeat, names);
        GameResult play = racingGame.play();


    }
}
