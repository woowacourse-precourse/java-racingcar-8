package racingcar.controller;

import racingcar.common.policy.MovePolicy;
import racingcar.common.policy.RandomMovePolicy;
import racingcar.model.Race;
import racingcar.service.RacingService;
import racingcar.view.InputView;
import racingcar.view.OutputView;

public class RacingController {

    private final InputView inputView;
    private final OutputView outputView;
    private final RacingService racingService;
    private final MovePolicy movePolicy;

    public RacingController(InputView inputView, OutputView outputView, RacingService racingService,
                            MovePolicy movePolicy) {
        this.inputView = inputView;
        this.outputView = outputView;
        this.racingService = racingService;
        this.movePolicy = movePolicy;
    }

    public RacingController(InputView inputView, OutputView outputView, RacingService racingService) {
        this(inputView, outputView, racingService, new RandomMovePolicy());
    }

    public void run() {
        String names = inputView.readCarNameInput();
        String rounds = inputView.readTotalRoundInput();

        Race race = racingService.createRace(names, rounds);
        outputView.printRoundResultMessage();

        while (racingService.hasNextRound(race)) {
            racingService.proceedOneRound(race, movePolicy);
            outputView.printCurrentRaceStatus(racingService.getCurrentRaceStatus(race));
        }

        outputView.printWinner(racingService.getWinners(race));
    }
}
