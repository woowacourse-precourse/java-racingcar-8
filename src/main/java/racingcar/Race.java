package racingcar;

import java.util.ArrayList;
import java.util.List;

public class Race {
    private List<Car> cars = new ArrayList<>();
    private Validator validator;

    public Race(String[] entry, Validator validator) {
        this.validator = validator;
        validator.validateCars(entry);
        for(String carName : entry) {
            this.cars.add(new Car(carName));
        }
    }

    public List<Car> lineUp() {
        return List.copyOf(this.cars);
    }
}
