package racingcar.dto;

import java.util.List;

public class RoundResult {
    private final List<CarStatus> carStatuses;

    public RoundResult(List<CarStatus> carStatuses) {
        this.carStatuses = carStatuses;
    }

    public List<CarStatus> carStatuses() {
        return carStatuses;
    }
}
