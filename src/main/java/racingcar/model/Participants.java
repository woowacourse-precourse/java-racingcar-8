package racingcar.model;

import java.util.List;
import racingcar.common.exception.ErrorMessage;
import racingcar.common.policy.MovePolicy;
import racingcar.snapshot.CarStatus;

public class Participants {
    private final List<Car> cars;

    public Participants(List<Car> cars) {
        validate(cars);
        this.cars = List.copyOf(cars);
    }

    private void validate(List<Car> cars) {
        if (cars.isEmpty()) {
            throw new IllegalArgumentException(ErrorMessage.NAME_LIST_EMPTY.getMessage());
        }
    }

    public void moveAll(MovePolicy movePolicy) {
        for (Car car : cars) {
            car.run(movePolicy);
        }
    }

    public List<CarStatus> getRaceStatus() {
        return cars.stream()
                .map(Car::getCarStatus)
                .toList();
    }

    public List<String> getWinner() {
        List<CarStatus> statuses = getRaceStatus();

        int max = statuses.stream()
                .mapToInt(CarStatus::position)
                .max()
                .orElse(0);

        return statuses.stream()
                .filter(s -> s.position() == max)
                .map(CarStatus::name)
                .toList();
    }
}
