package racingcar;

import java.util.List;
import java.util.stream.Collectors;

public class Application {
    public static void main(String[] args) {

        List<String> carNames = InputView.getCarNames();
        int tryCount = InputView.getTryCount();
        List<Car> cars = carNames.stream()
                .map(Car::new)
                .collect(Collectors.toList());
        racing(cars, tryCount);

    }

    // 입력받은 시도 횟수만큼 모든 자동차에 대해 전진/멈춤 과정을 반복한다.
    private static void racing(List<Car> cars, int tryCount) {
        for (int i = 0; i < tryCount; i++) {
            moveCars(cars);
        }
    }

    // 모든 자동차를 한 번씩 이동시키는 로직
    private static void moveCars(List<Car> cars) {
        for (Car car : cars) {
            car.move();
        }
    }
}
