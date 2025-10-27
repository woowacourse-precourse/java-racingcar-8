package racingcar.controller.dto;

import java.util.List;
import racingcar.domain.NameList;
import racingcar.domain.Racing;

public record RacingResponse(
        List<Racing> racingContainer,
        NameList winnerNames
) {
}