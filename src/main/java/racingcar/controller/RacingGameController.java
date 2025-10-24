package racingcar.controller;

import racingcar.domain.Cars;
import racingcar.domain.RandomMoveStrategy;
import racingcar.util.Parser;
import racingcar.util.Validator;
import racingcar.view.InputView;
import racingcar.view.OutputView;

import java.util.List;

public class RacingGameController {

    public void run() {

        try {
            // 1. 입력 검증 (Validation)
            List<String> carNames = getValidCarNames();
            int tryCount = getValidTryCount();

            // 2. 도메인 객체 생성 (Car, Cars)
            Cars cars = new Cars(carNames);

            // 3. 시뮬레이션 실행
            runRacingRounds(cars, tryCount);

            // 4. 최종 결과 출력
            List<String> winners = cars.getWinnerNames();
            OutputView.printWinners(winners);

        } catch (IllegalArgumentException e) {
            // 요구사항: IllegalArgumentException 발생 시 메시지 출력 후 종료
            System.out.println(e.getMessage());
        }
    }

    private List<String> getValidCarNames() {
        OutputView.printCarNamesInputMessage();
        String carNamesInput = InputView.readCarNames();
        List<String> carNames = Parser.parseCarNames(carNamesInput);
        Validator.validateCarNames(carNames);
        return carNames;
    }

    private int getValidTryCount() {
        OutputView.printTryCountInputMessage();
        String tryCountInput = InputView.readTryCount();
        Validator.validateTryCount(tryCountInput);
        return Parser.parseTryCount(tryCountInput);
    }

    private void runRacingRounds(Cars cars, int tryCount) {
        OutputView.printExecutionResultMessage();
        for (int i = 0; i < tryCount; i++) {
            cars.moveAll(new RandomMoveStrategy());
            List<String> roundStatus = cars.getCurrentStatuses();
            OutputView.printRoundStatus(roundStatus);
        }
    }
}
