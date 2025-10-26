package racingcar.service;

import java.util.List;
import racingcar.common.policy.MovePolicy;
import racingcar.model.Car;
import racingcar.model.CarName;
import racingcar.model.Participants;
import racingcar.model.Race;
import racingcar.snapshot.CurrentRaceStatus;
import racingcar.util.NameParser;
import racingcar.util.NumberParser;

public class RacingService {

    public RacingService() {
    }

    public Race createRace(String rawNames, String rawRounds) {
        List<String> names = NameParser.parseCommaSeparated(rawNames);
        List<Car> cars = names.stream().map(CarName::new).map(Car::new).toList();
        int rounds = NumberParser.parsePositiveInt(rawRounds);
        return new Race(new Participants(cars), rounds);
    }

    public boolean hasNextRound(Race race) {
        return race.hasNextRound();
    }

    public void proceedOneRound(Race race, MovePolicy policy) {
        race.proceedOneRound(policy);
    }

    public CurrentRaceStatus getCurrentRaceStatus(Race race) {
        return race.getRaceStatus();
    }

    public List<String> getWinners(Race race) {
        return race.winners();
    }
}
