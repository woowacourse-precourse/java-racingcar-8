package racingcar.controller;

import camp.nextstep.edu.missionutils.Randoms;
import java.util.List;
import racingcar.entity.Car;
import racingcar.entity.Cars;
import racingcar.entity.Position;
import racingcar.view.InputView;
import racingcar.view.OutputView;

public class RacingController {
    private final InputView inputView;
    private final OutputView outputView;

    public RacingController(InputView inputView, OutputView outputView) {
        this.inputView = inputView;
        this.outputView = outputView;
    }

    public void run() {
        Cars cars = new Cars(readCarNames());
        int tryCount = inputView.inputTryCount();
        for (int i = 0; i < tryCount; i++) {
            cars = cars.run(car -> Randoms.pickNumberInRange(0, 9) >= 4);
            outputView.printPosition(cars);
        }
        outputView.printWinner((cars.getWinner()));
    }

    private List<Car> readCarNames() {
        return inputView.inputCarNames().stream()
                .map(h -> new Car(h, Position.ZERO))
                .toList();
    }

}
