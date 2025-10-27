package racingcar.domain;

import java.util.ArrayList;
import java.util.List;

public class Race {

    private final List<Car> participants = new ArrayList<>();
    private final int totalRound;
    private int currentRound;

    public Race(List<Car> participants, int totalRound) {
        validateTotalRound(totalRound);
        this.participants.addAll(participants);
        this.totalRound = totalRound;
        this.currentRound = 0;
    }

    public void playRound() {
        if (this.currentRound >= this.totalRound) {
            throw new IllegalStateException("자동차 경주가 종료되었습니다.");
        }
        participants.forEach(Car::moveForward);
        currentRound++;
    }

    public boolean hasNextRound() {
        return this.currentRound < this.totalRound;
    }

    public List<Car> getParticipants() {
        return List.copyOf(this.participants);
    }

    public int getCurrentRound() {
        return currentRound;
    }

    public List<Car> getWinners() {
        if (this.currentRound < this.totalRound) {
            throw new IllegalStateException("아직 우승자가 결정되지 않았습니다.");
        }

        int maxPosition = participants.stream()
                .mapToInt(Car::getPosition)
                .max()
                .orElse(0);

        return participants.stream()
                .filter(car -> car.getPosition() == maxPosition)
                .toList();
    }

    private void validateTotalRound(int totalRound) {
        if (totalRound < 1) {
            throw new IllegalStateException("총 라운드는 1라운드 이상이어야 합니다.");
        }
    }
}