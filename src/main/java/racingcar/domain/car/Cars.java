package racingcar.domain.car;

import racingcar.domain.name.Names;
import racingcar.domain.move.MovePolicy;

import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class Cars {
    private final List<Car> cars;
    
    public Cars(List<Car> cars) {
        this.cars = List.copyOf(cars);
    }
    
    public static Cars from(Names names) {
        List<Car> carList = names.getNames().stream()
                .map(Car::createWithInitialPosition)
                .collect(Collectors.toList());
        return new Cars(carList);
    }
    
    public void moveAll(MovePolicy movePolicy) {
        for (Car car : cars) {
            car.move(movePolicy);
        }
    }
    
    public List<Car> findWinners() {
        Position maxPosition = findMaxPosition();
        return cars.stream()
                .filter(car -> car.getPosition().isSameAs(maxPosition))
                .collect(Collectors.toList());
    }
    
    private Position findMaxPosition() {
        return cars.stream()
                .map(Car::getPosition)
                .max(Comparator.comparing(Position::getValue))
                .orElse(Position.initial());
    }
    
    public List<Car> getCars() {
        return cars;
    }
}