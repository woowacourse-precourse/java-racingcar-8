package racingcar.controller;

import java.util.List;
import racingcar.dto.CarRacingRecord;
import racingcar.model.RacingGame;
import racingcar.service.RacingGameService;
import racingcar.validator.NameValidator;
import racingcar.validator.RoundNumberValidator;
import racingcar.view.InputView;
import racingcar.view.OutputView;

public class RacingGameController {

    private final RacingGameService racingGameService = new RacingGameService();

    public RacingGameController() {
    }

    public void run() {
        List<String> participantsNames = InputView.getParticipantsNames();
        NameValidator.validate(participantsNames);

        int roundNumber = InputView.getRoundNumber();

        RacingGame racingGame = racingGameService.getRacingGame(roundNumber, participantsNames);
        OutputView.printResultDialogue();
        while (racingGameService.hasNextRound()) {
            racingGameService.play();
            OutputView.printCurrentDistance(racingGame.getRacingsCars());
        }

        List<CarRacingRecord> carRacingRecords = racingGameService.updateRankings();
        OutputView.printWinnerAnnouncement(racingGameService.getWinners(carRacingRecords));
    }

}
