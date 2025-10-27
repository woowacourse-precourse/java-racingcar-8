package racingcar.controller;

import racingcar.domain.MovePolicy;
import racingcar.service.RacingGameService;
import racingcar.view.InputView;
import racingcar.view.OutputView;

import racingcar.domain.RandomNumberSupplier;

public class RacingGameController {

    private final RacingGameService racingGameService;

    public RacingGameController(final RacingGameService racingGameService) {
        this.racingGameService = racingGameService;
    }

    public void run() {
        String rawNames = InputView.readCarNames();
        String rawAttempts = InputView.readAttempts();
        OutputView.printExecutionHeader();
    }

    public void runWith(final String rawNames,
                        final String rawAttempts,
                        final RandomNumberSupplier supplier,
                        final MovePolicy policy) {
        throw new UnsupportedOperationException("아직 미구현");
    }
}
