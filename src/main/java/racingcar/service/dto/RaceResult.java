package racingcar.service.dto;

import java.util.List;
import java.util.Map;
import racingcar.dto.RacingCars;
import racingcar.entity.RacingCar;

public record RaceResult(
    RacingCars winners,
    RoundHistory roundHistory
) {
    public static RaceResult create(List<RacingCar> winners, Map<RacingCar, List<Boolean>> value) {
        return new RaceResult(RacingCars.create(winners), RoundHistory.create(value));
    }

}
