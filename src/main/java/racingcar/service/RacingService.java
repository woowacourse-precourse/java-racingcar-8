package racingcar.service;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.function.Function;
import java.util.stream.Collectors;
import racingcar.dto.RacingCars;
import racingcar.entity.RacingCar;
import racingcar.service.dto.RaceResult;
import racingcar.service.dto.RoundHistory;

public class RacingService {

    private final MoveStrategy moveStrategy;

    public RacingService(MoveStrategy moveStrategy) {
        this.moveStrategy = moveStrategy;
    }

    public RaceResult race(int tryCount, RacingCars racingCars){
        List<RacingCar> currentCars = new ArrayList<>(racingCars.value());

        Map<RacingCar, List<Boolean>> roundHistory = createRoundHistory(tryCount, currentCars);

        for(int i = 0; i < tryCount; i++){
            runOneRound(currentCars, roundHistory);
        }
        List<RacingCar> winners = findWinners(currentCars);

        return RaceResult.create(winners, roundHistory);
    }

    private List<RacingCar> findWinners(List<RacingCar> racingCars){
        TreeMap<Integer, List<RacingCar>> racingCarRanking = racingCars.stream()
            .collect(Collectors.groupingBy(
                RacingCar::getMoveCount,
                () -> new TreeMap<>(Collections.reverseOrder()),
                Collectors.toList()
            ));

        return racingCarRanking.firstEntry().getValue();
    }

    private Map<RacingCar, List<Boolean>> createRoundHistory(int tryCount, List<RacingCar> racingCars){
        return racingCars.stream()
            .collect(Collectors.toMap(Function.identity(), car -> new ArrayList<>(tryCount),
                (v1, v2) -> v1,
                LinkedHashMap::new)
            );
    }

    private void runOneRound(List<RacingCar> racingCars, Map<RacingCar, List<Boolean>> roundHistory){
        racingCars.forEach(racingCar -> {
            boolean result = move(racingCar);
            roundHistory.get(racingCar).add(result);
        });
    }

    private void recordMove(List<Boolean> round, boolean roundResult){
        round.add(roundResult);
    }

    private boolean move(RacingCar racingCar){
        if(moveStrategy.canMove(racingCar)){
            racingCar.move();
            return true;
        }
        return false;
    }

}
