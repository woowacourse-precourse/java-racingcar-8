package racingcar.model;

import java.util.List;

public record GameSnapshot(
        List<RoundSnapshot> roundSnapshots
) {
}
