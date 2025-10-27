package racingcar.controller;

import camp.nextstep.edu.missionutils.Randoms;
import racingcar.domain.Car;
import racingcar.domain.RacingCar;
import racingcar.view.InputView;
import racingcar.view.OutputView;

import java.util.ArrayList;
import java.util.List;

public class RacingController {

    public void run() {
        String[] names = InputView.inputCarNames();

        List<Car> cars = new ArrayList<>();
        for (String n : names) {
            cars.add(new Car(n.trim()));
        }

        int tryCount = InputView.inputTryCount();

        RacingCar game = new RacingCar(cars);
        RacingCar.RandomNumberGenerator rng =
                (s, e) -> Randoms.pickNumberInRange(s, e); // 0~9

        OutputView.printRaceResult();
        for (int i = 0; i < tryCount; i++) {
            game.raceOnce(rng);
            OutputView.printRound(game.getCars());
        }

        OutputView.printWinners(game.winners());
    }
}
