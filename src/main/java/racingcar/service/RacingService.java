package racingcar.service;

import java.util.List;
import racingcar.model.Car;
import racingcar.model.CarFactory;
import racingcar.model.Racing;
import racingcar.model.RacingRequest;

public class RacingService {
    private final Racing racing;

    public RacingService(RacingRequest request) {
        int totalTurn = Integer.parseInt(request.totalTurn());
        List<Car> cars = CarFactory.create(request);

        this.racing = new Racing(totalTurn, cars);
    }
}
