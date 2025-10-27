package racingcar.controller;

import racingcar.domain.Car;
import racingcar.domain.RacingGame;
import racingcar.util.Validator;
import racingcar.view.InputView;
import racingcar.view.OutputView;

import java.util.List;

public class GameController {

    private final InputView inputView;
    private final OutputView outputView;

    public GameController(InputView inputView, OutputView outputView) {
        this.inputView = inputView;
        this.outputView = outputView;
    }

    public void run() {
        // 자동차 이름 입력 받기 및 유효성 검사
        String namesInput = inputView.getCarNames();
        List<String> validNames = Validator.validateCarNames(namesInput);

        // 시도 횟수 입력 받기 및 유효성 검사
        String tryInput = inputView.getTryCount();
        int tryCount = Validator.validateTryCount(tryInput);

        // 경주할 자동차 및 게임 규칙 생성
        List<Car> cars = validNames.stream().map(Car::new).toList();
        RacingGame game = new RacingGame(cars);

        // 게임 실행 및 결과 출력
        outputView.printExecutionResultHeader();
        for (int i = 0; i < tryCount; i++) {
            game.playRound();
            outputView.printRoundResult(game.getCars());
        }

        // 최종 우승자 출력
        List<String> winners = game.getWinners();
        outputView.printWinners(winners);
    }
}
