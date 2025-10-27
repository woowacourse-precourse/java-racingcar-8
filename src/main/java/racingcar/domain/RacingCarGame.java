package racingcar.domain;

import java.util.List;

public class RacingCarGame {
    private List<Car> winners;
    private final List<Car> players;
    private final int totalTurn;
    private int currentTurn;

    public RacingCarGame(List<Car> cars, int totalTurn) {
        this.players = cars;
        this.totalTurn = totalTurn;
    }

    public List<Car> getWinners() {
        return this.winners;
    }

    public List<Car> getPlayers() {
        return this.players;
    }

    public int getTotalTurn() {
        return this.totalTurn;
    }

    public void updateCurrentTurn(int turn) {
        this.currentTurn = turn;
    }

    public void playOneTurn() {
        for (Car car : players)
            car.chooseAction();
    }

    public void play() {
        for (int turn = 0; turn < getTotalTurn(); turn++) {
            updateCurrentTurn(turn);
            playOneTurn();
        }
    }
}