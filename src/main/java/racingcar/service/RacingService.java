package racingcar.service;

import racingcar.domain.Car;
import racingcar.domain.MoveRule;
import racingcar.domain.Race;
import racingcar.support.OutputFormatter;

import java.util.ArrayList;
import java.util.List;

public class RacingService {
    public void runRounds(Race race, int tryCount, MoveRule rule, OutputFormatter formatter) {
        for (int i=0; i<tryCount; i++) {
            race.playOneRound(rule);
            formatter.printRound(race.getCars());
        }
    }

    public List<String> decideWinner(Race race) {
        int max = race.maxDistance();
        List<String> winners = new ArrayList<>();
        for (Car c : race.getCars()) {
            if (c.getDistance() == max)
                winners.add(c.getName());
        }

        return winners;
    }
}
