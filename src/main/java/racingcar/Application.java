package racingcar;

import racingcar.domain.Racing;
import racingcar.domain.WinnerCalculator;
import racingcar.util.RandomNumberGenerator;
import racingcar.view.InputView;
import racingcar.view.OutputView;

import java.util.List;

public class Application {
    public static void main(String[] args) {
        try {
            // 자동차 이름과 시도 횟수 입력 받기
            List<String> carNames = InputView.readCarNames();
            int tryCount = InputView.readTryCount();

            // 경주 준비
            Racing racing = new Racing(carNames, new RandomNumberGenerator());
            OutputView.printStartMessage();

            // 시도 횟수만큼 경주 반복
            for (int i = 0; i < tryCount; i++) {
                racing.race();
                OutputView.printRoundResult(racing.getCars());
            }

            // 우승자 계산 후 출력
            List<String> winners = WinnerCalculator.findWinners(racing.getCars());
            OutputView.printFinalWinners(winners);

        } catch (IllegalArgumentException e) {
            System.out.println("[ERROR] " + e.getMessage());
            throw e;
        }
    }
}
