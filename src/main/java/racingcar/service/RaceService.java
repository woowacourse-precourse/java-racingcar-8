package racingcar.service;

import racingcar.model.Car;
import racingcar.service.move.MoveStrategy;
import racingcar.view.OutputView;

import java.util.List;

public class RaceService {
    private final OutputView outputView;

    public RaceService() {
        this.outputView = new OutputView();
    }

    public void runRace(List<Car> cars, int moveCount, MoveStrategy moveStrategy) {
        System.out.println("실행 결과");

        for(int i=0; i<moveCount; i++) {
            for(Car car : cars) {
                if (moveStrategy.isMovable()) {
                    car.move();
                }
            }
            outputView.printRoundResult(cars);
        }
    }
}
