package racingcar.Controller;

import camp.nextstep.edu.missionutils.Randoms;
import racingcar.View.*;
import racingcar.Model.*;

import java.util.List;

public class RacingController {
    private Integer trialCount = 0;
    private List<Car> cars;

    public void run() {
        List<String>carNames = InputView.inputCarNames();
        trialCount = InputView.readTrialNumber();
        cars = CreateCar.createCar(carNames);
    }
    public void moveEachCar() {
        for (Car car : cars) {
            int randomNumbers = Randoms.pickNumberInRange(0, 9);
            if (randomNumbers >= 4) {
                car.move();
            }
            OutputView.printMoveStatus(car);
        }
    }
}
