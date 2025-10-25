package racingcar.factory;

import racingcar.domain.Car;
import racingcar.domain.Cars;

import java.util.List;
import java.util.stream.Collectors;

// 컨트롤러가 생성하지 않고 해당 클래스가 생성함
public class CarFactory {

    public Cars createCars(List<String> names){
        List<Car> cars = names.stream()
                .map(Car::createCar)
                .collect(Collectors.toList());

        return Cars.createCars(cars);
    }

}
