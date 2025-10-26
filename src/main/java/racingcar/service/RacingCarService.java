package racingcar.service;

import racingcar.domain.Car;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Random;
import java.util.stream.Collectors;

public class RacingCarService {
    public List<Car> parseCarName(String name){
        if(name == null || name.isBlank()){
            throw new IllegalArgumentException("자동차 이름을 입력하시오.");
        }

        String[] parseName = name.split(",");
        List<Car> cars = new ArrayList<>();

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
        List<Car> winnerCandidate = new ArrayList<>();
        int maxPosition = 0;
        for(Car car : cars){
            if(car.getPosition() > maxPosition){
                maxPosition = car.getPosition();
            }
        }

        for(Car car : cars){
            if(car.getPosition() == maxPosition){
                winnerCandidate.add(car);
            }
        }

        return winnerCandidate;
    }
}
