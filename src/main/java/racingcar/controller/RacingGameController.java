package racingcar.controller;

import java.util.List;
import racingcar.dto.CarRacingRecord;
import racingcar.model.RacingGame;
import racingcar.service.RacingGameService;
import racingcar.validator.NameValidator;
import racingcar.view.InputView;
import racingcar.view.OutputView;

public class RacingGameController {

    private final RacingGameService racingGameService;

    public RacingGameController(RacingGameService racingGameService) {
        this.racingGameService = racingGameService;
    }

    public void run() {
        List<String> participantsNames = InputView.getParticipantsNames();
        NameValidator.validate(participantsNames);

        int roundNumber = InputView.getRoundNumber();

        RacingGame racingGame = racingGameService.
            setUpGame(roundNumber, participantsNames);
        OutputView.printResultDialogue();
        while (racingGame.isRoundRemain()) {
            racingGameService.playRound(racingGame);
            OutputView.printCurrentDistance(racingGame.getRacingsCars());
        }

        List<CarRacingRecord> carRacingRecords = racingGameService.updateRankings(racingGame);
        OutputView.printWinnerAnnouncement(racingGameService.getWinners(carRacingRecords));
    }

}
