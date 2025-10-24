package racingcar.model;

import java.util.List;

public record RacingResponse(List<Racing> racingContainer, String winner) {
    public RacingResponse(List<Racing> racingContainer, List<String> winnerList) {
        this(racingContainer, String.join(",", winnerList));
    }
}