package racingcar.domain;

import java.util.List;

public class RacingCarGame {
    private final List<Car> players;
    private final int totalTurn;

    public RacingCarGame(List<Car> cars, int totalTurn) {
        this.players = cars;
        this.totalTurn = totalTurn;
    }

    public List<Car> getPlayers() {
        return this.players;
    }

    public int getTotalTurn() {
        return this.totalTurn;
    }

}
