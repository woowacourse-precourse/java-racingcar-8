package racingcar.service.dto;

import java.util.List;
import java.util.Map;
import racingcar.entity.RacingCar;

public record RaceResult(
    List<RacingCar> winners,
    Map<RacingCar, List<Boolean>> roundHistory
) {

}
