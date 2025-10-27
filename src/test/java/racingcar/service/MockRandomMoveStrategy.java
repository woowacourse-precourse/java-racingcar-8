package racingcar.service;

import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.Function;
import java.util.stream.Collectors;
import racingcar.dto.RacingCars;
import racingcar.entity.RacingCar;

public class MockRandomMoveStrategy implements MoveStrategy{

    private final Map<RacingCar, List<Boolean>> racingCarResults;
    private final Map<RacingCar, Integer> racingCarRounds;


    public MockRandomMoveStrategy(
        Map<RacingCar, List<Boolean>> racingCarResults
    ){
        this.racingCarResults = racingCarResults;
        this.racingCarRounds = racingCarResults.keySet().stream()
            .collect(Collectors.toMap(Function.identity(), car -> 0));
    }

    @Override
    public boolean canMove(RacingCar racingCar) {
        Integer currentRound = racingCarRounds.get(racingCar);
        Boolean result = racingCarResults.get(racingCar).get(currentRound);
        racingCarRounds.put(racingCar, currentRound + 1);

        return result;
    }

}
