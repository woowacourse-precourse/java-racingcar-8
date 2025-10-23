package racingcar.application;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import racingcar.domain.RacingCar;
import racingcar.domain.RacingCarManager;
import racingcar.domain.RacingCarSnapshot;
import racingcar.domain.RoundHistory;

public class RacingCarGame {
    private static final int MIN_ROUND_SIZE = 1;
    private static final int MAX_ROUND_SIZE = 1000;
    private final RacingCarManager manager;
    private final List<RoundHistory> gameHistory;

    private RacingCarGame(RacingCarManager manager, List<RoundHistory> gameHistory) {
        this.manager = manager;
        this.gameHistory = gameHistory;
    }

    private RacingCarGame(RacingCarManager manager) {
        this(manager, new ArrayList<>());
    }

    public static RacingCarGame from(List<String> racingCarNames) {
        RacingCarManager racingCarManager = RacingCarManager.from(racingCarNames);
        return new RacingCarGame(racingCarManager);
    }

    public void startRounds(int rounds) {
        validateRange(rounds);
        for (int round = 0; round < rounds; round++) {
            startRound();
        }
    }

    private void validateRange(int rounds) {
        if (rounds < MIN_ROUND_SIZE || rounds > MAX_ROUND_SIZE) {
            throw new IllegalArgumentException("라운드는 1회 이상, 1000회 이하여야 합니다.");
        }
    }

    public List<RoundHistory> getGameHistory() {
        return Collections.unmodifiableList(new ArrayList<>(gameHistory));
    }

    public List<RacingCar> findWinners() {
        return manager.findWinner();
    }

    private void startRound() {
        manager.moveCars();
        saveHistory(manager.getCarSnapshots());
    }

    private void saveHistory(List<RacingCarSnapshot> history) {
        gameHistory.add(RoundHistory.from(history));
    }

}
