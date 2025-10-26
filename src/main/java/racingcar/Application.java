package racingcar;

import racingcar.domain.RacingGame;
import racingcar.validation.Validator;
import racingcar.view.InputView;
import racingcar.view.OutputView;

import java.util.List;

public class Application {
    public static void main(String[] args) {
        runGame();
    }

    private static void runGame() {
        // 자동차 이름 입력 및 검증
        String carNamesInput = InputView.readCarNames();
        Validator.validateCarNames(carNamesInput);
        // 시도 횟수 입력 및 검증
        String tryCountInput = InputView.readTryCount();
        int tryCount = Validator.validateTryCount(tryCountInput);

        RacingGame game = new RacingGame(carNamesInput);

        OutputView.printExecutionResultHeader();

        for (int i = 0; i < tryCount; i++) {
            // 각 라운드 진행 및 결과 출력
            game.singleRound();
            OutputView.printRoundResult(game.getCars());
        }

        // 최종 우승자 선정 및 출력
        List<String> winners = game.findWinners();
        OutputView.printWinners(winners);
    }
}
