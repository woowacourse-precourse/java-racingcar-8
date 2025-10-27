package racingcar.service;

import racingcar.domain.Car;
import racingcar.utils.RandomNumberGenerator;
import racingcar.view.InputView;
import racingcar.domain.WinnerCalculator;
import racingcar.view.OutputView;

import java.util.ArrayList;
import java.util.List;

public class RacingGame {

    public void start(){
        List<String> carNames = InputView.readCarNames();
        int tryCount = InputView.readTryCount();

        List<Car> cars = createCars(carNames);
        OutputView.printStartMessage();

        for (int i = 0; i < tryCount; i++) {
            playRound(cars);
            OutputView.printRoundResult(cars);
        }

        List<String> winners = WinnerCalculator.calculateWinner(cars);
        OutputView.printWinners(winners);
    }

    private List<Car> createCars(List<String> carNames){
        List<Car> cars = new ArrayList<>();
        for (String carName : carNames) {
            cars.add(new Car(carName));
        }
        return cars;
    }

    private void playRound(List<Car> cars){
        for(Car car : cars){
            if(RandomNumberGenerator.canMove()){
                car.move();
            }
        }
    }
}
