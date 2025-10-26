package racingcar.snapshot;

import java.util.List;
import java.util.stream.Collectors;

public record CurrentRaceStatus(List<CarStatus> carStatusList) {

    public List<CarStatus> statuses() {
        return carStatusList;
    }

    public String format() {
        return carStatusList.stream()
                .map(CarStatus::format)
                .collect(Collectors.joining(System.lineSeparator()));
    }
}
