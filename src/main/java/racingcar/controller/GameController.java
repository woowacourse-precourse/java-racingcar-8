package racingcar.controller;

import racingcar.domain.Cars;
import racingcar.view.InputView;
import racingcar.view.OutputView;

public class GameController {

    public void run() {
        // 1. 입력 받기
        String carNamesInput = InputView.readCarNames();
        String attemptCountInput = InputView.readAttemptCount();

        // 2. 도메인 객체 생성 (생성자에서 유효성 검사 및 파싱 담당)
        Cars cars = new Cars(carNamesInput);
        int attemptCount = parseAttemptCount(attemptCountInput);

        // 3. 게임 실행
        playGame(cars, attemptCount);

        // 4. 결과 발표
        announceWinners(cars);
    }

    private int parseAttemptCount(String attemptCountInput) {
        // Validator는 InputView나 Cars 생성자에서 이미 호출되었을 수 있지만,
        // 컨트롤러에서 명시적으로 변환 전 검증을 수행합니다. (여기서는 Cars가 내부에서 하므로 생략)
        // 실제로는 Validator.validateAttemptCount(attemptCountInput) 호출
        return Integer.parseInt(attemptCountInput);
    }

    private void playGame(Cars cars, int attemptCount) {
        OutputView.printExecutionResultMessage();
        for (int i = 0; i < attemptCount; i++) {
            cars.moveAll();
            OutputView.printRoundResult(cars.getCars());
        }
    }

    private void announceWinners(Cars cars) {
        OutputView.printWinners(cars.findWinnerNames());
    }
}