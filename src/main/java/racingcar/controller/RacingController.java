package racingcar.controller;

import racingcar.model.Car;
import racingcar.model.Cars;
import racingcar.model.Race;
import racingcar.view.InputView;
import racingcar.view.OutputView;

import java.util.Arrays;
import java.util.List;

public class RacingController {
    private final InputView inputView;
    private final OutputView outputView;

    public RacingController(InputView inputView, OutputView outputView){
        this.inputView = inputView;
        this.outputView = outputView;
    }

    public void run(){
        List<Car> cars = createCars(inputView.inputRacingCar());
        int attemptCount = parseAttemptCount(inputView.inputAttemptCount());

        Race race = new Race(new Cars(cars), attemptCount);
        outputView.printResult();

        for (int i = 0; i < attemptCount; i++) {
            List<Car> roundResult = race.playRound();
            outputView.printRoundResult(roundResult);
        }

        outputView.printWinners(race.getWinners());
    }

    private List<Car> createCars(String input) {
        return Arrays.stream(input.split(","))
                .map(String::trim)
                .map(Car::new)
                .toList();
    }

    private int parseAttemptCount(String input) {
        try {
            return Integer.parseInt(input);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("시도 횟수는 숫자여야 합니다.");
        }
    }


}
