package racingcar.domain;

import java.util.List;

public class RoundHistory {
    private final List<RacingCarSnapshot> histories;

    public RoundHistory(List<RacingCarSnapshot> history) {
        this.histories = history;
    }

    public static RoundHistory from(List<RacingCarSnapshot> history) {
        return new RoundHistory(history);
    }

    public List<RacingCarSnapshot> getHistories() {
        return histories;
    }
}
