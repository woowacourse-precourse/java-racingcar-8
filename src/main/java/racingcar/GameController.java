package racingcar;

import java.util.List;

/**
 * 게임의 전체 흐름을 제어하는 컨트롤러 클래스
 */
public class GameController {

    /**
     * 게임을 시작하고 전체 로직을 실행합니다.
     * InputView와 OutputView의 정적(static) 메서드를 직접 호출합니다.
     */
    public void run() {
        // 1. 입력 받기 (static 메서드 호출)
        String carNamesInput = InputView.readCarNames();
        String tryCountInput = InputView.readTryCount();

        // 2. 유효성 검사 및 객체 생성
        int tryCount = Validator.parseTryCount(tryCountInput);
        RacingGame game = new RacingGame(carNamesInput);

        // 3. 실행 결과 출력 (static 메서드 호출)
        OutputView.printResultMessage();
        for (int i = 0; i < tryCount; i++) {
            game.runOneTurn();
            List<Car> cars = game.getCars();
            OutputView.printCurrentRoundResult(cars);
        }

        // 4. 최종 우승자 출력 (static 메서드 호출)
        List<String> winners = game.findWinners();
        OutputView.printWinners(winners);
    }
}