package racingcar.controller;

import racingcar.domain.Car;
import racingcar.view.InputView;
import racingcar.view.OutputView;

import java.util.List;

public class RacingGameController {

    public void run(){
        List<String> carNames = InputView.readCarNames();
        List<Car> cars = carNames.stream()
                .map(Car::new)
                .toList();

        int tryCount = InputView.readTryCount();

        System.out.println("\n실행 결과");

        for(int i = 0; i< tryCount; i++){
            playRound(cars);
        }
    }

    private void playRound(List<Car> cars){
        for(Car car : cars){
            car.move();
        }
        OutputView.printRoundResult(cars);
    }
}
