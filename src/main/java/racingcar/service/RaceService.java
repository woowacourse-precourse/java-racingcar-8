package racingcar.service;

import racingcar.model.Car;
import java.util.List;
import java.util.NoSuchElementException;

import camp.nextstep.edu.missionutils.Randoms;

public class RaceService {
    private List<Car> carList;

    public void createCars(String carNames){
        this.carList = CarFactory.createCars(carNames);
    }

    public List<Car> moveOneRound() {
        for(Car car : carList) {
            int num = Randoms.pickNumberInRange(0, 9);
            if(num >= 4){
                car.setDistance();
            }
        }
        return carList;
    }

    public List<String> selectWinners() {
        int maxDistance = carList.stream()
                .mapToInt(car -> car.getDistance().length())
                .max()
                .orElseThrow(() -> new NoSuchElementException("Car 객체가 없습니다."));

        return carList.stream()
                .filter(car -> car.getDistance().length() == maxDistance)
                .map(Car::getName)
                .toList();
    }
}
