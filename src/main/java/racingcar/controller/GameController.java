package racingcar.controller;

import racingcar.view.InputView;
import racingcar.view.OutputView;

public class GameController {

    public void run() {
        // 1) 입력
        String namesLine = InputView.readCarNames();
        String attemptsLine = InputView.readAttempts();

        // 2) 아직 게임 로직 없음 — 그대로 헤더만 출력
        OutputView.printRunHeader();

        // (다음 단계에서 namesLine / attemptsLine을 파싱·검증·실행에 사용할 예정)
    }
}
