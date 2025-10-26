package racingcar;

import racingcar.domain.util.Parser;
import racingcar.view.InputView;
import racingcar.view.OutputView;

public class Application {
    public static void main(String[] args) {
        CarRacing racing = new CarRacing(new InputView(), new OutputView(), new Parser());
        racing.playRacing();
    }
}
