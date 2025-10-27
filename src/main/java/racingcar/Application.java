package racingcar;

import racingcar.model.Car;
import racingcar.model.Cars;
import racingcar.view.InputView;
import racingcar.view.OutputView;

import java.util.List;

public class Application {
    public static void main(String[] args) {

        List<String> carNames = InputView.readCarNames();

        Cars cars = new Cars(carNames);

        int tryCount = InputView.readTryCount();

        OutputView.printStart();
        for (int i = 0; i < tryCount; i++) {
            cars.moveAll();               // 모든 자동차 전진 판단
            OutputView.printRaceStatus(cars); // 결과 출력
        }

        // 최종 우승자 출력
        List<Car> winners = cars.getWinners();
        OutputView.printWinners(winners);

    }
}
