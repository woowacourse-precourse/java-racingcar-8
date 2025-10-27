package racingcar.model.dto;

import java.util.List;

public record GameSnapshot(
        List<RoundSnapshot> roundSnapshots
) {
}
