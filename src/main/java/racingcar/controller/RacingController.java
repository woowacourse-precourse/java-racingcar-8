package racingcar.controller;

import racingcar.model.Car;
import racingcar.parser.CarNameParser;
import racingcar.validator.Validator;
import racingcar.view.InputView;
import racingcar.view.OutputView;

import java.util.Comparator;
import java.util.List;

public class RacingController {

    private final InputView inputView;
    private final OutputView outputView;
    private final Validator validator;

    public RacingController(InputView inputView, OutputView outputView, Validator validator) {
        this.inputView = inputView;
        this.outputView = outputView;
        this.validator = validator;
    }

    public void run() {
        String carNames = inputView.readCarNames();
        validator.validateCarNames(carNames);

        Integer attempts = inputView.readAttempts();
        validator.validateAttempts(attempts);

        List<String> carNameList = CarNameParser.parse(carNames);

        List<Car> carList = carNameList.stream()
                .map(Car::new)
                .toList();

        outputView.showRacingResultTitle();
        for (int i = 0; i < attempts; i++) {
            carList.forEach(Car::forward);
            outputView.showRacingResult(carList);
        }

        // 우승자 전진 횟수 구하기
        Car winner = carList.stream()
                .max(Comparator.comparing(Car::getForwardCount))
                .orElseThrow(() -> new IllegalArgumentException("우승자가 존재하지 않습니다."));
        int maxForwardCount = winner.getForwardCount();

        // 여러 명의 우승자 판별
        List<String> winnerList = carList.stream()
                .filter(car -> car.getForwardCount().equals(maxForwardCount))
                .map(Car::getName)
                .toList();

        outputView.showRacingWinner(winnerList);
    }
}
