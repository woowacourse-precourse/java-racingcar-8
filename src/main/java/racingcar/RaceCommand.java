package racingcar;

import java.util.List;

public record RaceCommand(
        List<String> carNames,
        int roundCount
) {
}
