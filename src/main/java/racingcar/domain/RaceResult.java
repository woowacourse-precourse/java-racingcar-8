package racingcar.domain;

import java.util.List;
import java.util.stream.Collectors;

public class RaceResult {
    private final List<Car> winners;
    
    public RaceResult(List<Car> winners) {
        this.winners = winners;
    }
    
    public List<Car> getWinners() {
        return winners;
    }
    
    public String getWinnerNames() {
        return winners.stream()
                .map(car -> car.getName().getName())
                .collect(Collectors.joining(", "));
    }
    
    public boolean hasSingleWinner() {
        return winners.size() == 1;
    }
    
    public boolean hasMultipleWinners() {
        return winners.size() > 1;
    }
    
    public int getWinnerCount() {
        return winners.size();
    }
    
    @Override
    public String toString() {
        return "최종 우승자 : " + getWinnerNames();
    }
}
