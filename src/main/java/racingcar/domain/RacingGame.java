package racingcar.domain;

import java.util.List;
import java.util.stream.Collectors;

public class RacingGame {
    private final Cars cars;
    private final int totalRounds;
    private int currentRound;
    
    public RacingGame(Cars cars, int totalRounds) {
        validateTotalRounds(totalRounds);
        this.cars = cars;
        this.totalRounds = totalRounds;
        this.currentRound = 0;
    }
    
    private void validateTotalRounds(int totalRounds) {
        if (totalRounds <= 0) {
            throw new IllegalArgumentException("시도 횟수는 1 이상이어야 합니다.");
        }
    }
    
    public boolean hasNextRound() {
        return currentRound < totalRounds;
    }
    
    public void playNextRound() {
        if (!hasNextRound()) {
            throw new IllegalStateException("더 이상 진행할 라운드가 없습니다.");
        }
        cars.moveAll();
        currentRound++;
    }
    
    public RaceResult getResult() {
        if (hasNextRound()) {
            throw new IllegalStateException("경주가 아직 완료되지 않았습니다.");
        }
        List<Car> winners = cars.getWinners();
        return new RaceResult(winners);
    }
    
    public Cars getCars() {
        return cars;
    }
    
    public int getCurrentRound() {
        return currentRound;
    }
    
    public int getTotalRounds() {
        return totalRounds;
    }
    
    public int getRemainingRounds() {
        return totalRounds - currentRound;
    }
    
    public boolean isFinished() {
        return !hasNextRound();
    }
}
