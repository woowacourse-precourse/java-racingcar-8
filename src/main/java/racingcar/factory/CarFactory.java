package racingcar.factory;

import racingcar.domain.Car;

import java.util.List;
import java.util.stream.Collectors;

// 컨트롤러가 생성하지 않고 해당 클래스가 생성함
public class CarFactory {

    public List<Car> createCars(List<String> names){
        return names.stream()
                .map(Car::createCar)
                .collect(Collectors.toList());
    }

}
