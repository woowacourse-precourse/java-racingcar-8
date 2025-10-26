package racingcar.dto;

import java.util.List;

public record Winners(
        List<String> winnerNames
) {
    public Winners(List<String> winnerNames) {
        this.winnerNames = winnerNames;
    }
}
