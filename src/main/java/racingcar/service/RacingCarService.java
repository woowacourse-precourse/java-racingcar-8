package racingcar.service;

import racingcar.domain.Car;

import java.util.ArrayList;
import java.util.List;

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
}
