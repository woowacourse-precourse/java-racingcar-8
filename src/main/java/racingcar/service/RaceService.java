package racingcar.service;

import camp.nextstep.edu.missionutils.Randoms;
import racingcar.model.Car;
import racingcar.view.OutputView;

import java.util.List;

public class RaceService {
    private final int FORWARD_THRESHOLD = 4;
    private final OutputView outputView;

    public RaceService() {
        this.outputView = new OutputView();
    }

    public void runRace(List<Car> cars, int moveCount) {
        System.out.println("실행 결과");

        for(int i=0; i<moveCount; i++) {
            for(Car car : cars) {
                int randomValue = Randoms.pickNumberInRange(0, 9);
                if (randomValue >= FORWARD_THRESHOLD) {
                    car.move();
                }
            }
            outputView.printRoundResult(cars);
        }
    }
}
