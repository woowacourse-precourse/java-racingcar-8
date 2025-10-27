package racingcar;

import racingcar.domain.Car;
import racingcar.domain.Race;
import racingcar.util.CarFactory;
import racingcar.view.InputView;

import java.util.List;

public class Application {
    public static void main(String[] args) {
        // TODO: 프로그램 구현

        try {
            /** Step 1 : 자동차 입력받기 ㄹ*/
            String carNamesInput = InputView.readCarNames();
            List<Car> cars = CarFactory.createCars(carNamesInput);

            // Race 횟수 입력받기
            int tryCount = InputView.readTryCount();

            // Race 시작
            Race race = new Race(cars, tryCount);
            race.start();

        } catch (IllegalArgumentException e) {
            System.out.println("[ERROR] " + e.getMessage());
        }
    }
}
