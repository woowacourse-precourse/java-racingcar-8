package racingcar.controller;

import racingcar.view.InputView;
import racingcar.view.OutputView;
import racingcar.support.NameParser;
import racingcar.support.AttemptsParser;
import racingcar.domain.Cars;
import racingcar.domain.strategy.MoveStrategy;
import racingcar.domain.strategy.RandomMoveStrategy;
import racingcar.application.RacingGame;

import java.util.List;

public class GameController {

    public void run() {
        // 1) 입력
        String namesLine = InputView.readCarNames();
        String attemptsLine = InputView.readAttempts();

        // 2) 파싱/검증
        List<String> names = NameParser.parseNames(namesLine);
        int attempts = AttemptsParser.parseAttempts(attemptsLine);

        // 3) 도메인 준비
        Cars cars = Cars.from(names);
        final MoveStrategy strategy = RandomMoveStrategy.INSTANCE;

        // 4) 실행 결과 헤더
        OutputView.printRunHeader();

        // 5) 라운드 실행 + 매 라운드 출력
        new RacingGame().play(cars, attempts, strategy);

        // 6) 최종 우승자 출력
        OutputView.printWinners(cars.winnerNames());
    }
}
