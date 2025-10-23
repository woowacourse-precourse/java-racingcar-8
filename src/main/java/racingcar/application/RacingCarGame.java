package racingcar.application;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import racingcar.constants.ExceptionMessage;
import racingcar.domain.RacingCar;
import racingcar.domain.RacingCarManager;
import racingcar.domain.RacingCarSnapshot;
import racingcar.domain.RoundHistory;
import racingcar.domain.strategy.MoveStrategy;

public class RacingCarGame {
    private static final int MIN_ROUND_SIZE = 1;
    private static final int MAX_ROUND_SIZE = 1000;
    private final RacingCarManager manager;
    private final List<RoundHistory> gameHistory = new ArrayList<>();


    private RacingCarGame(RacingCarManager manager) {
        this.manager = manager;
    }

    public static RacingCarGame from(RacingCarManager racingCarManager) {
        return new RacingCarGame(racingCarManager);
    }

    public void startRounds(int rounds, MoveStrategy strategy) {
        validateRange(rounds);
        for (int round = 0; round < rounds; round++) {
            startRound(strategy);
        }
    }

    private void validateRange(int rounds) {
        if (rounds < MIN_ROUND_SIZE || rounds > MAX_ROUND_SIZE) {
            throw new IllegalArgumentException(
                    ExceptionMessage.INVALID_ROUND_RANGE.getMessage(MIN_ROUND_SIZE, MAX_ROUND_SIZE));
        }
    }

    public List<RoundHistory> getGameHistory() {
        return Collections.unmodifiableList(new ArrayList<>(gameHistory));
    }

    public List<RacingCar> findWinners() {
        return manager.findWinner();
    }

    private void startRound(MoveStrategy strategy) {
        manager.moveCars(strategy);
        saveHistory(manager.getCarSnapshots());
    }

    private void saveHistory(List<RacingCarSnapshot> history) {
        gameHistory.add(RoundHistory.from(history));
    }

}
