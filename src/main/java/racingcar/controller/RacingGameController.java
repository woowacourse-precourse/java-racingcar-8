package racingcar.controller;

import racingcar.util.Parser;
import racingcar.util.Validator;
import racingcar.view.InputView;
import racingcar.view.OutputView;

import java.util.List;

public class RacingGameController {

    public void run() {
        // 1. 입력을 받습니다.
//        OutputView.printCarNamesInputMessage();
//        String carNamesInput = InputView.readCarNames();
//
//        OutputView.printTryCountInputMessage();
//        String tryCountInput = InputView.readTryCount();
        try {
            List<String> carNames = getValidCarNames();
            int tryCount = getValidTryCount();
        } catch (IllegalArgumentException e) {
            // 요구사항: IllegalArgumentException 발생 시 메시지 출력 후 종료
            System.out.println(e.getMessage());
        }

        // 2. TODO: 입력 검증 (Validation)
        // 3. TODO: 도메인 객체 생성 (Car, Cars)
        // 4. TODO: 시뮬레이션 실행
        // 5. TODO: 최종 결과 출력
    }

    // indent 2를 넘지 않도록 메서드 분리
    private List<String> getValidCarNames() {
        OutputView.printCarNamesInputMessage();
        String carNamesInput = InputView.readCarNames();
        List<String> carNames = Parser.parseCarNames(carNamesInput);
        Validator.validateCarNames(carNames);
        return carNames;
    }
    // indent 2를 넘지 않도록 메서드 분리
    private int getValidTryCount() {
        OutputView.printTryCountInputMessage();
        String tryCountInput = InputView.readTryCount();
        Validator.validateTryCount(tryCountInput);
        return Parser.parseTryCount(tryCountInput);
    }
}
