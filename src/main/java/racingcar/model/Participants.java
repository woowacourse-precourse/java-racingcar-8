package racingcar.model;

import java.util.List;
import racingcar.common.policy.MovePolicy;
import racingcar.snapshot.CarStatus;

public class Participants {
    private final List<Car> cars;

    public Participants(List<Car> cars) {
        this.cars = List.copyOf(cars);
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
