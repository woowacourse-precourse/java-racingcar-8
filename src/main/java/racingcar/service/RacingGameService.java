package racingcar.service;

import java.util.List;
import racingcar.dto.CarRacingRecord;
import racingcar.model.Car;
import racingcar.model.RacingGame;
import racingcar.utility.Ranker;

public class RacingGameService {

    private RacingGame racingGame;

    public RacingGameService() {
    }

    public RacingGame getRacingGame(int roundNumber, List<String> participantsNames) {
        this.racingGame = new RacingGame(roundNumber);

        for (String name : participantsNames) {
            this.racingGame.addParticipants(new Car(name));
        }

        return this.racingGame;
    }

    public boolean hasNextRound() {
        return this.racingGame.isRoundRemain();
    }


    public void play() {
        racingGame.play();
    }

    public List<String> getWinners(List<CarRacingRecord> participants) {
        return Ranker.getWinners(participants);
    }

    public List<CarRacingRecord> updateRankings() {
        return Ranker.updatedCarRecord(racingGame.getRacingsCars());
    }
}
