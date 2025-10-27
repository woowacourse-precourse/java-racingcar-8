package racingcar.model;

import java.util.List;

public record RoundSnapshot(
        List<CarSnapshot> carSnapshots
) {
}
