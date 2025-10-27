package racingcar.controller;

import racingcar.domain.Cars;
import racingcar.domain.RacingRound;
import racingcar.domain.RandomNumberSupplier;
import racingcar.domain.MovePolicy;
import racingcar.service.RacingGameService;
import racingcar.view.OutputView;

import java.util.List;

public class RacingGameController {

    private final RacingGameService racingGameService;

    public RacingGameController(final RacingGameService racingGameService) {
        this.racingGameService = racingGameService;
    }

    public void run() {
        throw new UnsupportedOperationException("아직 미구현");
    }

    public void runWith(final String rawNames,
                        final String rawAttempts,
                        final RandomNumberSupplier supplier,
                        final MovePolicy policy) {

        final List<String> names = racingGameService.parseNames(rawNames);
        final int attempts = racingGameService.parseAttempts(rawAttempts);
        final Cars cars = racingGameService.prepareCars(names);

        OutputView.printExecutionHeader();

        for (int i = 0; i < attempts; i++) {
            RacingRound.play(cars, supplier, policy);
            OutputView.printProgressOf(cars);
            System.out.println(); // 차수 구분을 위한 빈 줄
        }

        final List<String> winners = racingGameService.determineWinners(cars);
        OutputView.printWinners(winners);
    }
}
