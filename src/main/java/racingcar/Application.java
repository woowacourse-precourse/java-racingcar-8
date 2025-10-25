package racingcar;

import java.util.List;

public class Application {
    public static void main(String[] args) {

        List<String> carNames = InputView.getCarNames();
        System.out.println(carNames);
        int tryCount = InputView.getTryCount();
        System.out.println(tryCount);

    }
}
