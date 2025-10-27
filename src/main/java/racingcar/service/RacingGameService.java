package racingcar.service;

import java.util.List;
import racingcar.dto.CarRacingRecord;
import racingcar.model.Car;
import racingcar.model.RacingGame;
import racingcar.utility.Ranker;

public class RacingGameService {


    public RacingGameService() {
    }

    public RacingGame setUpGame(int roundNumber, List<String> participantsNames) {
        RacingGame racingGame = new RacingGame(roundNumber);

        for (String name : participantsNames) {
            racingGame.addParticipants(new Car(name));
        }

        return racingGame;
    }

    public boolean hasNextRound(RacingGame racingGame) {
        return racingGame.isRoundRemain();
    }


    public void playRound(RacingGame racingGame) {
        racingGame.play();
    }

    public List<String> getWinners(List<CarRacingRecord> participants) {
        return Ranker.getWinners(participants);
    }

    public List<CarRacingRecord> updateRankings(RacingGame racingGame) {
        return Ranker.updatedCarRecord(racingGame.getRacingsCars());
    }
}
