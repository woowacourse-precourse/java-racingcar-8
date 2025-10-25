package racingcar.controller;

import racingcar.model.Car;
import racingcar.model.MoveStrategy;
import racingcar.model.RacingGame;
import racingcar.model.RandomMoveStrategy;
import racingcar.model.WinnerService;
import racingcar.view.InputView;
import racingcar.view.OutputView;

import java.util.List;
import java.util.stream.Collectors;

/**
 * MVC 패턴의 컨트롤러 역할.
 * 게임의 전체 흐름(입력 -> 로직 -> 출력)을 제어합니다.
 */
public class RacingController {

    private final InputView inputView;
    private final OutputView outputView;
    private final WinnerService winnerService;
    private final MoveStrategy moveStrategy; // 실제 런타임에 사용될 전략

    public RacingController() {
        this.inputView = new InputView();
        this.outputView = new OutputView();
        this.winnerService = new WinnerService();
        this.moveStrategy = new RandomMoveStrategy(); // 실제 랜덤 전략 주입
    }

    /**
     * 전체 자동차 경주 게임을 실행합니다.
     */
    public void run() {
        try {
            // 1. 입력 (이름 유효성 검사 1차: 중복)
            List<String> names = inputView.readCarNames();
            // 2. Car 생성 (이름 유효성 검사 2차: 길이, 빈 값)
            List<Car> cars = createCarsFromNames(names);
            // 3. 시도 횟수 입력 (유효성 검사: 숫자, 양수)
            int tryCount = inputView.readTryCount();

            // 4. 게임 로직 (게임 생성 및 실행)
            RacingGame game = new RacingGame(cars, moveStrategy);
            runGameRounds(game, tryCount);

            // 5. 결과 (우승자 판별 및 출력)
            List<String> winners = winnerService.findWinners(game.getCars());
            outputView.printWinners(winners);

        } catch (IllegalArgumentException e) {
            // 요구 사항: 예외 발생 시 메시지 출력 후 종료
            System.out.println(e.getMessage());
        }
    }

    private List<Car> createCarsFromNames(List<String> names) {
        try {
            return names.stream()
                    .map(Car::new) // 이 시점에서 Car 생성자가 이름 길이(1~5자, 빈 값) 검증
                    .collect(Collectors.toList());
        } catch (IllegalArgumentException e) {
            // Car 생성자에서 발생한 예외도 동일하게 처리
            throw e;
        }
    }

    private void runGameRounds(RacingGame game, int tryCount) {
        outputView.printExecutionResultHeader();
        for (int i = 0; i < tryCount; i++) {
            game.runRound();
            outputView.printRoundResult(game.getCars());
        }
    }
}