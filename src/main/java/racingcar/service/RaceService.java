package racingcar.service;

import camp.nextstep.edu.missionutils.Randoms;
import java.util.ArrayList;
import java.util.List;
import java.util.function.IntSupplier;
import racingcar.dto.RaceCommand;
import racingcar.dto.RaceResult;
import racingcar.domain.Car;
import racingcar.domain.Race;
import racingcar.dto.RaceResult.PlayerResult;
import racingcar.dto.RaceResult.RoundResult;

public class RaceService {

    private static final int MIN_VALUE = 0;
    private static final int MAX_VALUE = 9;

    private final IntSupplier movingStrategy;

    public RaceService() {
        this(() -> Randoms.pickNumberInRange(MIN_VALUE, MAX_VALUE));
    }

    public RaceService(IntSupplier movingStrategy) {
        this.movingStrategy = movingStrategy;
    }

    public RaceResult race(RaceCommand raceCommand) {
        int roundCount = raceCommand.roundCount();
        List<Car> cars = raceCommand.carNames().stream()
                .map(Car::new)
                .toList();
        Race race = new Race(cars, roundCount, movingStrategy);
        List<RoundResult> roundResults = new ArrayList<>();

        while (race.hasNextRound()) {
            race.playRound();

            List<PlayerResult> playerResults = race.getParticipants()
                    .stream()
                    .map(car -> new PlayerResult(car.getName(), car.getPosition()))
                    .toList();
            RoundResult roundResult = new RoundResult(race.getCurrentRound(), playerResults);
            roundResults.add(roundResult);
        }

        List<String> winnerNames = race.getWinners().stream()
                .map(Car::getName)
                .toList();
        return new RaceResult(roundResults, winnerNames);
    }
}

