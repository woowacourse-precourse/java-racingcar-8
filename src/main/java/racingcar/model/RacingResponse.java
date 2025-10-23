package racingcar.model;

import java.util.List;

public record RacingResponse(String winner) {
    public RacingResponse(List<String> winnerList) {
        this(String.join(",", winnerList));
    }
}