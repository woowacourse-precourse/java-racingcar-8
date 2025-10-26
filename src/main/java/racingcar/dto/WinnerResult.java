package racingcar.dto;

import java.util.List;

public class WinnerResult {
    private final List<String> winners;

    public WinnerResult(List<String> winners) {
        this.winners = winners;
    }

    public List<String> winners() {
        return winners;
    }
}

