package racingcar.domain;

import java.util.ArrayList;
import java.util.List;
import racingcar.domain.util.RandomNumberGenerator;

public class CarNames {
    private final List<CarName> carNames;

    private CarNames(List<CarName> carNames) {
        validate(carNames);
        this.carNames = carNames;
    }

    public static CarNames of(List<CarName> carNames) {
        return new CarNames(carNames);
    }

    public Cars createCars() {
        List<Car> carList = new ArrayList<>();

        for(CarName carName : carNames) {
            Distance distance = Distance.from(0);
            Car newCar = Car.create(carName, distance, new RandomNumberGenerator());
            carList.add(newCar);
        }
        return Cars.of(carList);
    }

    private void validate(List<CarName> carNames) {
        List<CarName> distinctNames = carNames.stream()
                .distinct()
                .toList();

        if(distinctNames.size() != carNames.size()) {
            throw new IllegalArgumentException("이름은 중복될 수 없습니다");
        }
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        CarNames otherNames = (CarNames) o;

        return this.carNames.equals(otherNames.carNames);
    }

    @Override
    public int hashCode() {
        return carNames.hashCode();
    }
}
