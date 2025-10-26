package racingcar.domain;

import java.util.ArrayList;
import java.util.List;

// 자동차 객체 생성을 담당하는 팩토리 클래스
public class CarFactory {
    // 이름 목록을 받아 자동차 리스트를 생성
    public static List<Car> createCars(List<String> carNames) {
        List<Car> cars = new ArrayList<>();
        for (int i = 0; i < carNames.size(); i++) {
            cars.add(new Car(carNames.get(i)));
        }
        return cars;
    }
}

