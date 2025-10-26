package racingcar.application.dto;

import java.util.Collections;
import java.util.List;
import java.util.Optional;

public record RaceResultDto(List<List<CarStatusDto>> roundsStatus, List<String> winners) {

    public RaceResultDto(List<List<CarStatusDto>> roundsStatus, List<String> winners) {
        this.roundsStatus = Optional.ofNullable(roundsStatus)
            .map(Collections::unmodifiableList)
            .orElse(Collections.emptyList());

        this.winners = Optional.ofNullable(winners)
            .map(Collections::unmodifiableList)
            .orElse(Collections.emptyList());
    }
}
