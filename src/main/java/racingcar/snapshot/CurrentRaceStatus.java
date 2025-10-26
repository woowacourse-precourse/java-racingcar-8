package racingcar.snapshot;

import java.util.List;

public record CurrentRaceStatus(List<CarStatus> carStatusList) {
    public List<CarStatus> statuses() {
        return carStatusList;
    }
}
