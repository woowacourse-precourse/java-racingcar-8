package racingcar.domain.car;

import racingcar.domain.name.Names;

import java.util.List;
import java.util.stream.Collectors;

public class Cars {
    private final List<Car> cars;
    
    private Cars(List<Car> cars) {
        this.cars = List.copyOf(cars);
    }
    
    public static Cars from(Names names) {
        List<Car> carList = names.getNames().stream()
                .map(Car::createWithInitialPosition)
                .collect(Collectors.toList());
        return new Cars(carList);
    }
    
    public List<Car> getCars() {
        return cars;
    }
}