package racingcar;

import racingcar.domain.Cars;
import racingcar.dto.RoundResultDto;
import racingcar.game.RacingGame;
import racingcar.util.RandomNumberGenerator;
import racingcar.util.RandomNumberGeneratorImpl;
import racingcar.view.InputView;
import racingcar.view.OutputView;

import java.util.List;

public class Application {
    public static void main(String[] args) {
        // 자동차 이름 입력
        List<String> carNames = InputView.inputCarNames();

        // 시도 횟수 입력
        int tryCount = InputView.inputTryCount();

        // 자동차 생성
        Cars cars = Cars.from(carNames);

        // 난수 구현체 생성
        RandomNumberGenerator randomNumberGenerator = new RandomNumberGeneratorImpl();

        // 게임 초기화
        RacingGame racingGame = new RacingGame(cars, randomNumberGenerator);

        // 게임 시작
        OutputView.printTitle();
        List<RoundResultDto> results = racingGame.go(tryCount);

        // 결과 출력
        OutputView.printRoundResult(results);

        // 우승자 출력
        OutputView.printWinners(cars.getWinnerNames());
    }
}
