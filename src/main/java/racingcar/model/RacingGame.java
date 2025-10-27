package racingcar.model;

import racingcar.utils.RandomNumberGenerator;
import java.util.ArrayList;
import java.util.List;

public class RacingGame {
    private final Cars cars;
    private final RandomNumberGenerator randomNumberGenerator;
    
    public RacingGame(Cars cars, RandomNumberGenerator randomNumberGenerator) {
        this.cars = cars;
        this.randomNumberGenerator = randomNumberGenerator;
    }
    
    public void playRound() {
        List<Integer> randomValues = generateRandomValues();
        cars.moveAll(randomValues);
    }
    
    private List<Integer> generateRandomValues() {
        List<Integer> randomValues = new ArrayList<>();
        int carCount = cars.getCars().size();
        
        for (int i = 0; i < carCount; i++) {
            randomValues.add(randomNumberGenerator.generate());
        }
        
        return randomValues;
    }
    
    public Cars getCars() {
        return cars;
    }
    
    public List<String> getWinners() {
        return cars.getWinners();
    }
}