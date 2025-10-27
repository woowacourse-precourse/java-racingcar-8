package racingcar.service;

import camp.nextstep.edu.missionutils.Randoms;
import racingcar.controller.RacingController;
import racingcar.model.Car;
import racingcar.view.OutputView;

import java.util.ArrayList;
import java.util.List;

import static java.lang.Math.max;

public class RacingService {
    private final RacingController racingController = new RacingController();

    public void runGame(List<String> carNames, int trialCount) {
        List<Car> cars = createCars(carNames);

        OutputView.printFirst();

        for (int i = 0; i < trialCount; i++) {
            playRound(cars);
            OutputView.printRoundResult(cars);
        }

        List<Car> winners = getWinners(cars);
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

    private List<Car> getWinners(List<Car> cars){
        int maxMoves = 0;
        List<Car> winners = new ArrayList<Car>();

        for(Car car : cars){
            maxMoves = max(maxMoves,car.getMoves());
        }

        for(Car car : cars){
            if(car.getMoves() == maxMoves){
                winners.add(car);
            }
        }

        return winners;
    }
}
