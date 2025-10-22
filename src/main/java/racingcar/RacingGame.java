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
    
    public List<String> findWinners() {
        // 가장 멀리 간 자동차들을 우승자로 선정
        int maxPosition = findMaxPosition();
        return getWinnerNames(maxPosition);
    }
    
    private int findMaxPosition() {
        // 모든 자동차 중 최대 이동 거리 찾기
        int maxPosition = 0;
        for (Car car : cars) {
            if (car.getPosition() > maxPosition) {
                maxPosition = car.getPosition();
            }
        }
        return maxPosition;
    }
    
    private List<String> getWinnerNames(int maxPosition) {
        List<String> winners = new ArrayList<>();
        for (Car car : cars) {
            if (car.getPosition() == maxPosition) {
                winners.add(car.getName());
            }
        }
        return winners;
    }
}