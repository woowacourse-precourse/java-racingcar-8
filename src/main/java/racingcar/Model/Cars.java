package racingcar.Model;

import java.util.List;

public class Cars {
    private final List<Car> cars;
    public Cars(List<String> carNames) {
        this.cars = carNames.stream()
            .map(Car::new)
            .toList();
    }

    public void tryMoveAll(List<Integer> randomNumbers) {
        for (int i = 0; i < cars.size(); i++) {
            cars.get(i).tryMove(randomNumbers.get(i));
        }
    }

    public List<Integer> getAllPositions() {
        return cars.stream()
            .map(Car::getCurrentPosition)
            .toList();
    }

    public List<CarState> getAllStates() {
        return cars.stream()
                .map(car -> new CarState(car.getName(), car.getCurrentPosition()))
                .toList();
    }

    public List<String> getWinners() {
        Integer maxPosition = findMaxPosition();

        return cars.stream()
            .filter(car -> car.getCurrentPosition().equals(maxPosition))
            .map(Car::getName)
            .toList();
    }

    private Integer findMaxPosition(){
        return cars.stream()
            .map(Car::getCurrentPosition)
            .max(Integer::compareTo)
            .orElse(0);
    }
}
