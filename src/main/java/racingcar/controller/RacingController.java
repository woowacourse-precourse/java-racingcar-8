package racingcar.controller;

import racingcar.exception.InputValidator;
import racingcar.model.Car;
import racingcar.model.Cars;
import racingcar.service.RacingService;
import racingcar.utils.Parser;
import racingcar.view.Input;
import racingcar.view.Output;

import java.util.List;
import java.util.stream.Stream;

public class RacingController {
    Input inputView = new Input();
    Output outputView = new Output();
    Parser parser = new Parser();
    InputValidator inputValidator = new InputValidator();

    RacingService racingService = new RacingService();

    public void run() {
        try {
            String carNames = inputView.readCarName();

            // 전체 자동차 문자열 체크
            inputValidator.validateCarNames(carNames);

            // 개별 자동차 이름 체크
            List<String> carNamesList = parser.splitCarNames(carNames, ",");
            inputValidator.validateCarName(carNamesList);

            // 시도 횟수 입력
            String tryCount = inputView.readCarNumber();
            inputValidator.validateTryCount(tryCount);

            // 자동차 경주 게임 시작
            Cars cars = new Cars(carNamesList);
            racingService.runRace(cars, tryCount, outputView);

            // 우승자 출력
            Stream<Car> winnerCars = racingService.getWinners(cars);
            outputView.printWinners(winnerCars);
        } catch(Exception e) {
            throw new IllegalArgumentException(e.getMessage(), e);
        }
    }
}
