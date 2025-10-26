package racingcar.service;

import camp.nextstep.edu.missionutils.Randoms;
import racingcar.controller.RacingController;
import racingcar.model.Car;
import racingcar.view.OutputView;

import java.util.List;

public class RacingService {
    private final RacingController racingController = new RacingController();

    public void runGame(List<String> carNames, int trialCount) {
        List<Car> cars = createCars(carNames);

        OutputView.printFirst();

        for (int i = 0; i < trialCount; i++) {
            playRound(cars);
            OutputView.printRoundResult(cars);
        }
    }

    private List<Car> createCars(List<String> carNames) {
        return carNames.stream()
                .map(Car::new)
                .toList();
    }

    private void playRound(List<Car> cars){
        for(Car car : cars){
            int randomNumber = Randoms.pickNumberInRange(0,9);
            car.move(randomNumber);
        }
    }
}
