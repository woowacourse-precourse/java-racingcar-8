package racingcar;

import camp.nextstep.edu.missionutils.Console;

public class Application {
    public static void main(String[] args) {
        InputView inputView = new InputView();

        inputView.inputCarNames();
        inputView.inputAttemptCount();

        Console.close();
    }
}
