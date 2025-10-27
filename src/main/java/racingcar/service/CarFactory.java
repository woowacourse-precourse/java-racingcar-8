package racingcar.service;

import racingcar.model.Car;
import java.util.ArrayList;
import java.util.List;

/*
* 자동차 이름 리스트를 받아 Car 객체 리스트를 생성하는 팩토리 클래스
* - 객체 생성 책임을 분리하여 코드의 응집도 향상
* */
public class CarFactory {
    public List<Car> createCars(List<String> names) {
        List<Car> cars = new ArrayList<>();

        for(String name : names) {
            cars.add(new Car(name));
        }

        return cars;
    }
}
