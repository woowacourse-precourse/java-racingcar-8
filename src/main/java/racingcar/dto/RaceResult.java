package racingcar.dto;

import java.util.List;

public record RaceResult(
        List<RoundResult> roundResults,
        List<String> winners
) {

    public record RoundResult(
            int round,
            List<PlayerResult> players
    ) {
    }

    public record PlayerResult(
            String name,
            int position
    ) {
    }
}
