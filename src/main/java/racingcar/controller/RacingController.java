package racingcar.controller;

import camp.nextstep.edu.missionutils.Console;
import racingcar.io.InputHandler;
import racingcar.io.OutputHandler;
import racingcar.service.RacingService;

import java.util.List;

/**
 * 자동차 경주 게임의 컨트롤러 클래스
 * 사용자 입력을 받고 게임 로직을 실행하며 결과를 출력한다.
 */
public class RacingController {

    /**
     * 자동차 이름을 입력받고 검증한다.
     *
     * @return 검증된 자동차 이름 목록
     */
    private List<String> inputCarNames() {
        System.out.println(OutputHandler.message("GAME_START"));
        String carNamesInput = Console.readLine();
        return InputHandler.inputCarNames(carNamesInput);
    }

    /**
     * 시도 횟수를 입력받고 검증한다.
     *
     * @return 검증된 시도 횟수
     */
    private int inputAttemptCount() {
        System.out.println(OutputHandler.message("ATTEMPT_COUNT"));
        String attemptCountInput = Console.readLine();
        return InputHandler.inputAttemptCount(attemptCountInput);
    }

    /**
     * 자동차 경주 게임을 시작한다.
     * 사용자 입력을 받아 게임을 초기화하고 실행한다.
     */
    public void startGame() {
        List<String> carNames = inputCarNames();
        int attemptCount = inputAttemptCount();

        RacingService racingService = new RacingService(carNames, attemptCount);
        racingService.runGame();
        racingService.announceWinners();
    }
}
