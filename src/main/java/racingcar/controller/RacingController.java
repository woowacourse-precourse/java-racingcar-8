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
     * 자동차 경주 게임을 시작한다.
     * 사용자 입력을 받아 게임을 초기화하고 실행한다.
     */
    public void startGame() {
        System.out.println(OutputHandler.message("GAME_START"));
        String carNamesInput = Console.readLine();
        List<String> carNames = InputHandler.inputCarNames(carNamesInput);

        // 시도 횟수 입력 받기
        System.out.println(OutputHandler.message("ATTEMPT_COUNT"));
        String attemptCountInput = Console.readLine();
        int attemptCount = InputHandler.inputAttemptCount(attemptCountInput);

        // 게임 실행
        RacingService racingService = new RacingService(carNames, attemptCount);
        racingService.runGame();
        racingService.announceWinners();
    }
}
