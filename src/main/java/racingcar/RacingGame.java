package racingcar;

import java.util.ArrayList;
import java.util.List;

public class RacingGame {
    private final List<Car> cars;
    
    public RacingGame(List<String> carNames) {
        this.cars = createCars(carNames);
    }
    
    private List<Car> createCars(List<String> carNames) {
        List<Car> cars = new ArrayList<>();
        for (String name : carNames) {
            cars.add(new Car(name.trim()));
        }
        return cars;
    }
    
    public List<Car> getCars() {
        return cars;
    }
    
    public void playRound() {
        for (Car car : cars) {
            car.move();
        }
    }
    
    public void playGame(int raceCount) {
        for (int round = 0; round < raceCount; round++) {
            playRound();
        }
    }
}