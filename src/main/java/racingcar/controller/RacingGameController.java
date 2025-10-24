package racingcar.controller;

import racingcar.view.InputView;
import racingcar.view.OutputView;

public class RacingGameController {

    public void run() {
        // 1. 입력을 받습니다.
        OutputView.printCarNamesInputMessage();
        String carNamesInput = InputView.readCarNames();

        OutputView.printTryCountInputMessage();
        String tryCountInput = InputView.readTryCount();

        // 2. TODO: 입력 검증 (Validation)
        // 3. TODO: 도메인 객체 생성 (Car, Cars)
        // 4. TODO: 시뮬레이션 실행
        // 5. TODO: 최종 결과 출력
    }

}
