package racingcar.domain;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class RacingCarGame {
    private List<Car> winners;
    private final List<Car> players;
    private final int totalTurn;
    private int currentTurn;
    private final List<TurnSnapshot> history = new ArrayList<>();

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

    public List<TurnSnapshot> getHistory() {
        return history;
    }

    public void updateCurrentTurn(int turn) {
        this.currentTurn = turn;
    }

    public void playOneTurn() {
        for (Car car : players)
            car.chooseAction();
    }

    public void recordTurn() {
        for (Car car : players) {
            history.add(new TurnSnapshot(
                    currentTurn,
                    car,
                    car.getTotalDistance()
            ));
        }
    }

    public void play() {
        for (int turn = 0; turn < getTotalTurn(); turn++) {
            updateCurrentTurn(turn);
            playOneTurn();
            recordTurn();
        }
    }

    public void decideWinner() {
        if (players.isEmpty()) {
            throw new IllegalArgumentException("우승자를 결정할 자동차들이 존재하지 않습니다. ");
        }

        Car leader = Collections.max(players);  // Comparable 활용

        this.winners = players.stream()
                .filter(car -> car.compareTo(leader) == 0)  // 오버라이드한 Comparable로 비교
                .toList();
    }
}