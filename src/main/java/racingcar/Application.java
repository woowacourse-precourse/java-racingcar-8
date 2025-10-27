package racingcar;

import racingcar.model.Car;
import racingcar.model.Cars;
import racingcar.view.InputView;

import java.util.List;

public class Application {
    public static void main(String[] args) {

        List<String> carNames = InputView.readCarNames();

        Cars cars = new Cars(carNames);

        int tryCount = InputView.readTryCount();

        System.out.println("실행 결과");
        for (int i = 0; i < tryCount; i++) {  // 5회 반복
            cars.getCars().forEach(Car::tryMove);
            cars.getCars().forEach(System.out::println);
            System.out.println();
        }
    }
}
