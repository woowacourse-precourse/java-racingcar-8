package racingcar.model;

import java.util.List;

public record RacingResponse(
        List<Racing> racingContainer,
        List<String> winnerNames
) {
}