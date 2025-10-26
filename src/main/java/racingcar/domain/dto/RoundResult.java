package racingcar.domain.dto;

import java.util.List;
import racingcar.domain.RacingCars;

public record RoundResult(List<CarStatus> carStatuses) {

    public static RoundResult from(RacingCars racingCars) {
        List<CarStatus> statuses = racingCars.getCars().stream()
                .map(CarStatus::from)
                .toList();
        return new RoundResult(statuses);
    }
}
