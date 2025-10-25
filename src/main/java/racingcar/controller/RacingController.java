package racingcar.controller;

import racingcar.model.Car;
import racingcar.service.CarService;
import racingcar.service.RandomNumberService;
import racingcar.service.WinnerService;
import racingcar.view.InputView;
import racingcar.view.OutputView;

import java.util.ArrayList;
import java.util.List;

public class RacingController {
    private final CarService carService = new CarService();
    private final RandomNumberService randomNumberService = new RandomNumberService();
    private final WinnerService winnerService = new WinnerService();
    private OutputView outputView = new OutputView();
    private InputView inputView = new InputView();
    private List<Car> cars = new ArrayList<>();

    public void run() {
        String carNames = inputView.carName();
        int count = 0;
        try {
            count = Integer.parseInt(inputView.frequency());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("숫자만 입력하세요.");
        }
        cars = carService.separateCar(carNames);
        for (int i = 0; i < count; i++) {
            winCar(cars);
            outputView.executionResults(cars);
        }

        List<String> winnerNames = winnerService.whoWinner(cars);
        StringBuilder stringBuilder = new StringBuilder();
        if (winnerNames.size() == 1) {
            stringBuilder.append(winnerNames.getFirst());
            outputView.showWinner(stringBuilder.toString());
        }
        else {
            for (int i = 0; i < winnerNames.size(); i++) {
                if (i == winnerNames.size() - 1) {
                    stringBuilder.append(winnerNames.get(i));
                } else {
                    stringBuilder.append(winnerNames.get(i)).append(", ");
                }
            }
            outputView.showWinner(stringBuilder.toString());
        }
    }

    private void winCar(List<Car> cars) {
        for (Car car : cars) {
            checkWin(car);
        }
    }

    private void checkWin(Car car) {
        if (randomNumberService.randomNumber()) {
            car.winGame();
        }
    }
}
