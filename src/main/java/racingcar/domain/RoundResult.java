package racingcar.domain;

import java.util.List;

public record RoundResult(List<CarStatus> carStatuses) {

    public static RoundResult from(RacingCars racingCars) {
        List<CarStatus> statuses = racingCars.getCars().stream()
                .map(CarStatus::from)
                .toList();
        return new RoundResult(statuses);
    }
}
