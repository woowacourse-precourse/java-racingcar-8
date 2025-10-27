package racingcar;

import racingcar.domain.Car;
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
        } catch (IllegalArgumentException e) {
            System.out.println("[ERROR] " + e.getMessage());
        }

        //
        int tryCount = InputView.readTryCount();
    }
}
