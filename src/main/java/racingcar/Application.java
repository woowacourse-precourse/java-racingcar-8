package racingcar;

import racingcar.view.InputView;

import java.util.List;

public class Application {
    public static void main(String[] args) {
        // 1. 사용자로부터 자동차 이름 입력받기
        List<String> carNames = InputView.readCarNames();
        System.out.println("입력된 자동차 이름: " + carNames);

        int tryCount = InputView.readTryCount();
        System.out.println("시도 횟수: " + tryCount);
    }
}
