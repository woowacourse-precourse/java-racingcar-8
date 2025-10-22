package racingcar;

import racingcar.controller.RacingGameController;
import racingcar.util.InputValidator;
import racingcar.view.InputView;
import racingcar.view.OutputView;
import racingcar.view.ResultFormatter;

public class Application {

  public static void main(String[] args) {
    InputView inputView = new InputView();
    OutputView outputView = new OutputView();
    RacingGameController gameController = new RacingGameController(inputView,outputView);
    gameController.execute();
  }
}
