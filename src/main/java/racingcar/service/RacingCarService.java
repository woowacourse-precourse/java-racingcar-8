package racingcar.service;

import racingcar.domain.Car;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class RacingCarService {

    public List<Car> parseCarName(String name){
        if(name == null || name.isBlank()){
            throw new IllegalArgumentException("자동차 이름을 입력하시오.");
        }

        String[] parseName = name.split(",");
        List<Car> cars = new ArrayList<>();

        for(String names : parseName){
            names = names.trim();
            cars.add(new Car(names));
        }
        return cars;
    }

    public void moveCars(List<Car> cars){
        Random random = new Random();
        for(Car car : cars){
            int number = random.nextInt(10);
            if(number >= 4){
                car.increasePostion();
            }
        }
    }

    public List<Car> findWinners(List<Car> cars){

        List<Car> winnerCandidate = new ArrayList<>();
        int maxPosition = 0;
        for(Car car : cars){
            if(car.getPostion() > maxPosition){
                maxPosition = car.getPostion();
            }
        }

        for(Car car : cars){
            if(car.getPostion() == maxPosition){
                winnerCandidate.add(car);
            }
        }

        return winnerCandidate;
    }
}
