package racingcar.service;

import camp.nextstep.edu.missionutils.Randoms;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import racingcar.model.Car;
import racingcar.model.CarFactory;
import racingcar.model.Racing;
import racingcar.model.RacingRequest;

public class RacingService {
    private final Racing racing;
    private final List<Racing> racingContainer;

    private RacingService(Racing racing) {
        this.racingContainer = new ArrayList<>();
        this.racing = racing;
    }

    public static RacingService requestOf(RacingRequest request) {
        int totalTurn = Integer.parseInt(request.totalTurn());
        List<Car> cars = CarFactory.create(request);

        Racing racing = new Racing(totalTurn, cars);
        return new RacingService(racing);
    }

    public void processRacing() {
        while(racing.getNowTurn() < racing.getLastTurn()) {
            processTurn();
            addRacingContainer();
        }
    }

    public void processTurn() {
        List<Car> cars = racing.getCars();

        for (Car car : cars) {
            int power = Randoms.pickNumberInRange(0, 9);
            car.injectPower(power);
        }

        racing.completeTurn();
    }

    public void addRacingContainer() {
        Racing clonedRacing = racing.selfClone();
        racingContainer.add(clonedRacing);
    }

    public List<Racing> getRacingContainer() {
        return racingContainer;
    }

    public List<String> getWinnerNames() {
        List<Car> cars = this.racing.getCars();

        Car winnableCar = Collections.max(cars);
        int winnableScore = winnableCar.getDashStatus();

        return cars.stream()
                .filter(car -> car.getDashStatus() == winnableScore)
                .map(Car::getName)
                .toList();
    }
}
