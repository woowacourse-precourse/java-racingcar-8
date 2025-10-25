package racingcar;

import racingcar.view.InputView;

import java.util.List;

public class Application {
    public static void main(String[] args) {
        try {
            List<String> carNames = InputView.readCarNames();
            int tryCount = InputView.readTryCount();
            System.out.println("입력 완료!");
        } catch (IllegalArgumentException e) {
            System.out.println("[ERROR] " + e.getMessage());
            throw e;
        }
    }
}
