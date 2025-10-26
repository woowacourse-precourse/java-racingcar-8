package racingcar;

import java.util.ArrayList;
import java.util.List;

public class Race {
    private List<Car> cars = new ArrayList<>();
    private Validator validator;
    private NumberGenerator numberGenerator;

    public Race(String[] entry, Validator validator, NumberGenerator numberGenerator) {
        this.validator = validator;
        this.numberGenerator = numberGenerator;
        validator.validateCars(entry);
        for(String carName : entry) {
            this.cars.add(new Car(carName));
        }
    }

    public List<Car> lineUp() {
        return List.copyOf(this.cars);
    }

    public void doRound(NumberGenerator numberGenerator) {
        for(Car car : this.cars) {
            car.move(numberGenerator.generate());
        }
    }
}
