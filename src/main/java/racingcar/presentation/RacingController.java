package racingcar.presentation;

import racingcar.application.RacingService;
import racingcar.domain.RacingGame;
import racingcar.domain.Winner;
import racingcar.infrastructure.ConsoleInputView;
import racingcar.infrastructure.ConsoleOutputView;
import racingcar.infrastructure.RandomMoveStrategy;

import java.util.List;

public class RacingController {
    private final RacingService racingService;
    private final ConsoleInputView inputView;
    private final ConsoleOutputView outputView;

    public RacingController() {
        this.racingService = new RacingService(new RandomMoveStrategy());
        this.inputView = new ConsoleInputView();
        this.outputView = new ConsoleOutputView();
    }

    public void run() {
        try {
            List<String> carNames = inputView.getCarNames();
            int attemptCount = inputView.getAttemptCount();
            
            RacingGame racingGame = racingService.createRacingGame(carNames, attemptCount);
            
            System.out.println("\n실행 결과");
            for (int i = 0; i < attemptCount; i++) {
                racingGame.playRound(racingService.getMoveStrategy());
                List<String> results = racingService.getCurrentResults(racingGame);
                outputView.printRacingResults(results);
            }
            
            Winner winner = racingService.determineWinner(racingGame);
            outputView.printWinner(winner.getDisplayString());
            
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
            throw e; // 예외를 다시 던져서 애플리케이션이 종료되도록 함
        }
    }
}
