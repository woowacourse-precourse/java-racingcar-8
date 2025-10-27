package racingcar.controller.dto;

import racingcar.model.dto.GameSnapshot;
import java.util.List;

public record GameResultDto(
        GameSnapshot gameSnapshot,
        List<String> winners
) {
}