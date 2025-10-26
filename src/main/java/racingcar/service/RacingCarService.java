package racingcar.service;

import racingcar.domain.Car;

import java.util.*;
import java.util.stream.Collectors;

public class RacingCarService {
    public List<Car> parseCarName(String name){
        if(name == null || name.isBlank()){
            throw new IllegalArgumentException("자동차 이름을 입력하시오.");
        }

        return Arrays.stream(name.split(","))
                .map(String::trim)
                .map(Car::new)
                .collect(Collectors.toList());
    }

    public void moveCars(List<Car> cars){
        Random random = new Random();
        for(Car car : cars){
            int number = random.nextInt(10);
            if(number >= 4){
                car.increasePosition();
            }
        }
    }

    public List<Car> findWinners(List<Car> cars){
        if(cars.isEmpty()){
            return List.of();
        }

        Optional<Car> maxCar= cars.stream()
                .max(Comparator.comparing(Car::getPosition));

        int maxPosition = maxCar.get().getPosition();

        return cars.stream()
                .filter(car -> car.getPosition() == maxPosition)
                .collect(Collectors.toList());
    }
}
