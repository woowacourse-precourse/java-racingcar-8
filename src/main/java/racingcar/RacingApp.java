package racingcar;

import racingcar.view.InputView;

public class RacingApp {

    public void run() {
        String[] names = InputView.readCarNames();
        int tryCount = InputView.readTryCount();
        // 이후 커밋에서 게임 실행 로직 연결
    }
}