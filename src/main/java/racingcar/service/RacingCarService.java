package racingcar.service;

import camp.nextstep.edu.missionutils.Randoms;
import racingcar.domain.Car;

import java.util.*;
import java.util.stream.Collectors;

public class RacingCarService {
    public List<Car> parseCarName(String name){
        if(name.replace(",", "").isBlank()){
            throw new IllegalArgumentException("자동차 이름을 잘못 입력하셨습니다.");
        }
        String[] names = name.split(",");
        Set<String> uniqueNames = new HashSet<>();

        for(String carName : names){
            String trimmedName = carName.trim();

            if(trimmedName.isBlank()){
                throw new IllegalArgumentException("자동차 이름을 잘못 입력하셨습니다.");
            }
            if(!uniqueNames.add(carName)){
                throw new IllegalArgumentException("자동차 이름이 중복되었습니다. 다시 입력해주세요.");
            }
        }
        return Arrays.stream(name.split(","))
                .map(String::trim)
                .map(Car::new)
                .collect(Collectors.toList());
    }

    public void moveCars(List<Car> cars){
        for(Car car : cars){
            int number = Randoms.pickNumberInRange(0,9);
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
