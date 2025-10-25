package racingcar.service.dto;

import java.util.List;
import java.util.Map;
import racingcar.entity.RacingCar;

public record RoundHistory(
    Map<RacingCar, List<Boolean>> value
) {
    public static RoundHistory create(Map<RacingCar, List<Boolean>> value) {
        return new RoundHistory(value);
    }
}
