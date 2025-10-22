package racingcar.controller;

import racingcar.model.Car;
import racingcar.parser.CarNameParser;
import racingcar.view.InputView;
import racingcar.view.OutputView;

import java.util.Comparator;
import java.util.List;

public class RacingController {

    private final InputView inputView;
    private final OutputView outputView;

    public RacingController(InputView inputView, OutputView outputView) {
        this.inputView = inputView;
        this.outputView = outputView;
    }

    public void run() {
        String carNames = inputView.readCarNames();
        Integer attempts = inputView.readAttempts();

        List<Car> carList = createCarList(carNames);

        outputView.showRacingResultTitle();
        playRacing(carList, attempts);

        Integer maxForwardCount = findMaxForwardCount(carList);
        List<String> winnerList = findWinners(carList, maxForwardCount);

        outputView.showRacingWinner(winnerList);
    }

    private List<Car> createCarList(String carNames) {
        List<String> carNameList = CarNameParser.parse(carNames);
        return carNameList.stream()
                .map(Car::new)
                .toList();
    }

    private void playRacing(List<Car> carList, Integer attempts) {
        for (int i = 0; i < attempts; i++) {
            carList.forEach(Car::forward);
            outputView.showRacingResult(carList);
        }
    }

    private Integer findMaxForwardCount(List<Car> carList) {
        Car firstWinner = carList.stream()
                .max(compareByForwardCount())
                .orElseThrow(() -> new IllegalArgumentException("우승자가 존재하지 않습니다."));
        return firstWinner.getForwardCount();
    }

    private List<String> findWinners(List<Car> carList, Integer maxForwardCount) {
        return carList.stream()
                .filter(car -> car.getForwardCount().equals(maxForwardCount))
                .map(Car::getName)
                .toList();
    }

    private static Comparator<Car> compareByForwardCount() {
        return Comparator.comparing(Car::getForwardCount);
    }
}
