package racingcar;

import racingcar.view.InputView;
import java.util.List;

public class Application {
    public static void main(String[] args) {
        // TODO: 프로그램 구현
        InputView inputView = new InputView();
        List<String> carNames = inputView.getCarNames();
    }
}
