package racingcar.model;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class RaceService {
    private final int totalRound;
    private final RacingCars racingCars;
    private final Map<Integer, String> roundResult;

    public RaceService(int totalRound, RacingCars racingCars) {
        this.totalRound = totalRound;
        this.racingCars = racingCars;
        this.roundResult = new HashMap<>();
    }

    public Map<Integer, String> startRace(){
        for(int i = 1; i <= totalRound; i++){
            racingCars.oneRoundPlay();
            roundResult.put(i,oneRoundResult(racingCars));
        }
        return roundResult;
    }

    private String oneRoundResult(RacingCars racingCars){
        StringBuilder sb = new StringBuilder();
        racingCars.getRacingCars().forEach(car ->
                sb.append(car.getCarName())
                        .append(" : ")
                        .append("-".repeat(car.getPosition()))
                        .append("\n")
        );
        return sb.toString();
    }
}
