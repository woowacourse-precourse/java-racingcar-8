package racingcar.service;

import camp.nextstep.edu.missionutils.Randoms;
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

    public void startRacingGame() {
        while(racing.getNowTurn() < racing.getLastTurn()) {
            processTurn();
        }
    }

    public void processTurn() {
        List<Car> cars = racing.getCars();

        for (Car car : cars) {
            int power = Randoms.pickNumberInRange(0, 9);
            car.injectedPower(power);
        }

        racing.completeTurn();
    }
}
