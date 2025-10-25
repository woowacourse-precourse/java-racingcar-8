package racingcar.service;

import camp.nextstep.edu.missionutils.Randoms;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import racingcar.model.Car;
import racingcar.model.CarFactory;
import racingcar.model.Racing;
import racingcar.model.RacingRequest;
import racingcar.model.Validator;

public class RacingService {
    private final Racing racing;
    private final List<Racing> racingContainer;

    private RacingService(Racing racing) {
        this.racingContainer = new ArrayList<>();
        this.racing = racing;
    }

    public static RacingService requestOf(RacingRequest request) {
        Validator.validateRacingRequest(request);

        String totalTurn = request.totalTurn();
        int totalTurnInt = Integer.parseInt(totalTurn);
        
        List<Car> cars = CarFactory.create(request);

        Racing racing = new Racing(totalTurnInt, cars);

        return new RacingService(racing);
    }

    public void processRacing() {
        while(racing.isProgress()) {
            processTurn();
            addRacingContainer();
        }
    }

    public void processTurn() {
        List<Car> cars = racing.getCars();

        for (Car car : cars) {
            int power = Randoms.pickNumberInRange(0, 9);
            car.tryDash(power);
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
