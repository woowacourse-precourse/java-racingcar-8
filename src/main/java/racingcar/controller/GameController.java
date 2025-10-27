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
        List<String> names = NameParser.parseNames(namesLine);     // 빈값/길이/중복 검증
        int attempts = AttemptsParser.parseAttempts(attemptsLine); // 자연수 검증

        // 3) 도메인 준비
        Cars cars = Cars.from(names);
        MoveStrategy strategy = new RandomMoveStrategy();

        // 4) 실행 결과 헤더 출력
        OutputView.printRunHeader();

        // 5) 라운드 실행 + 매 라운드 출력
        new RacingGame().play(cars, attempts, strategy);
    }
}
