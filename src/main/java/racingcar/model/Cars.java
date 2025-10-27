package racingcar.model;

import java.util.List;

public record Cars(List<Car> carList) {

    /**
     * List에 저장된 각각의 Car의 move 함수를 호출하는 함수
     */
    public void move() {
        carList.forEach(Car::move);
    }

    /**
     *
     * @return
     */
    public List<Car> getList() {
        return carList;
    }
}
