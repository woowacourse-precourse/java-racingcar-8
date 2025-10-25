package racingcar.domain;

import java.util.ArrayList;
import java.util.List;

public class Cars {

    private final List<Car> value;

    public Cars(List<Car> value) {
        this.value = value;
    }

    public static Cars from(String[] carNames) {

        List<Car> carList = new ArrayList<>();

        for (String carName : carNames) {

            Car car = Car.of(carName);
            carList.add(car);

            if (carList.size() > 5) {
                throw new IllegalArgumentException();
            }
        }

        return new Cars(carList);
    }

    public List<Car> getValue() {
        return value;
    }

    public String toString() {
        return value.stream().map(Car::getName).reduce("", (a, b) -> a + b + "\n");
    }
}
