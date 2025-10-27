package racingcar.domain;

import java.util.ArrayList;
import java.util.List;

public class RacingResult {
    private final List<RacingRoundResult> roundsResult;
    private final List<String> winners;

    public RacingResult() {
        roundsResult = new ArrayList<>();
        winners = new ArrayList<>();
    }

    public void addRoundResult(RacingRoundResult roundResult) {
        roundsResult.add(roundResult);
    }

    public void addWinner(String winner) {
        winners.add(winner);
    }

    public List<RacingRoundResult> getRacingRoundsResult() {
        return roundsResult;
    }

    public List<String> getWinners() {
        return winners;
    }
}
