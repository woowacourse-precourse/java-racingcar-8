package racingcar;

import racingcar.view.InputView;

public class Application {
    public static void main(String[] args) {
        InputView inputView = new InputView();

        String carNames = inputView.readCarNames();
        String attempts = inputView.readAttempts();

        System.out.println("carNames = " + carNames);
        System.out.println("attempts = " + attempts);
    }
}
