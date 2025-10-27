package racingcar.domain;

import java.util.Collections;
import java.util.List;

public class Cars {

    private final List<Car> cars;

    public Cars(List<Car> cars) {
        this.cars = cars;
    }

    // 한 라운드에서 각 자동차가 받을 난수 리스트를 받아서 이동 시도
    public void moveAllWith(List<Integer> numbers) {
        for (int i = 0; i < cars.size(); i++) {
            Car car = cars.get(i);
            int number = numbers.get(i);
            car.moveIfPossible(number);
        }
    }

    // 현재 상태를 조회할 수 있도록 읽기 전용 조회 제공
    public List<Car> asList() {
        return Collections.unmodifiableList(cars);
    }
}