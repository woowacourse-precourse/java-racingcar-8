package racingcar.service;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import racingcar.common.policy.MovePolicy;
import racingcar.model.Race;
import racingcar.snapshot.CarStatus;
import racingcar.snapshot.CurrentRaceStatus;

public class RacingService {

    public Race createRace(String rawNames, int rounds) {
        List<String> names = Arrays.stream(rawNames.split(","))
                .map(String::trim)
                .filter(s -> !s.isEmpty())
                .collect(Collectors.toList());
        return Race.of(names, rounds);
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
        List<CarStatus> statuses = race.getRaceStatus().statuses();
        int max = statuses.stream().mapToInt(CarStatus::position).max().orElse(0);
        return statuses.stream()
                .filter(s -> s.position() == max)
                .map(CarStatus::name)
                .collect(Collectors.toList());
    }
}
