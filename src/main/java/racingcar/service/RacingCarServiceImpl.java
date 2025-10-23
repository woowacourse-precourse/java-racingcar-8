package racingcar.service;

import java.util.ArrayList;
import java.util.List;
import racingcar.exception.EmptyCarNameException;
import racingcar.exception.InvalidCarNameLengthException;
import racingcar.model.Car;

public class RacingCarServiceImpl implements RacingCarService {

    @Override
    public List<Car> parseCarNames(String carName) {
        String[] carNames = carName.split(",");
        List<Car> cars = new ArrayList<>();

        for (String name : carNames) {
            validateCarName(name);
            cars.add(new Car(name, 0));
        }

        return cars;
    }

    private void validateCarName(String carName) {
        if (carName.isBlank()) {
            throw new EmptyCarNameException("자동차 이름은 비어 있을 수 없습니다.");
        }
        if (carName.length() > 5) {
            throw new InvalidCarNameLengthException("차 이름은 5자 이하여야 합니다.");
        }
    }
}
