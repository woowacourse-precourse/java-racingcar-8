package racingcar;

import java.util.ArrayList;
import java.util.List;

public class Race {
    private List<Car> cars = new ArrayList<>();
    private Validator validator;
    private NumberGenerator numberGenerator;

    public Race(List<String> entry, Validator validator, NumberGenerator numberGenerator) {
        this.validator = validator;
        this.numberGenerator = numberGenerator;
        validator.validateCars(entry);
        for (String carName : entry) {
            this.cars.add(new Car(carName));
        }
    }

    public List<Car> lineUp() {
        return List.copyOf(this.cars);
    }

    public void doRound() {
        for (Car car : this.cars) {
            car.move(this.numberGenerator.generate());
        }
    }

    public List<String> winners() {
        List<String> winners = new ArrayList<>();
        int maxPositon = this.maxPosition();
        for (Car car : this.cars) {
            if (car.position() == maxPositon) {
                winners.add(car.name());
            }
        }
        return winners;
    }

    private int maxPosition() {
        int maxPosition = Integer.MIN_VALUE;
        for (Car car : this.cars) {
            if (car.position() > maxPosition) {
                maxPosition = car.position();
            }
        }
        return maxPosition;
    }

    public List<CarDto> status() {
        List<CarDto> roundStatus = new ArrayList<>();
        for(Car car : this.cars) {
            roundStatus.add(car.toDto());
        }
        return roundStatus;
    }
}
