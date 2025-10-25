package racingcar;

import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

public class Application {
    public static void main(String[] args) {

        List<String> carNames = InputView.getCarNames();
        int tryCount = InputView.getTryCount();
        List<Car> cars = carNames.stream()
                .map(Car::new)
                .collect(Collectors.toList());

        System.out.println("\n실행 결과");
        racing(cars, tryCount);

        List<String> winnerNames = getWinners(cars);
        OutputView.printWinners(winnerNames);

    }

    // 입력받은 시도 횟수만큼 모든 자동차에 대해 전진/멈춤 과정을 반복한다.
    private static void racing(List<Car> cars, int tryCount) {
        for (int i = 0; i < tryCount; i++) {
            moveCars(cars);
            OutputView.printRoundResult(cars);
        }
    }

    // 모든 자동차를 한 번씩 이동시키는 로직
    private static void moveCars(List<Car> cars) {
        for (Car car : cars) {
            car.move();
        }
    }

    // 최대 거리와 우승자 선정 로직
    private static List<String> getWinners(List<Car> cars) {
        // 자동차들 중 가장 많이 전진한 최대 거리를 계산한다.
        int maxPosition = getMaxPosition(cars);

        // 최대 거리와 동일한 전진 거리를 가진 모든 자동차를 우승자로 선정한다.
        return cars.stream()
                .filter(car -> car.getPosition() == maxPosition)
                .map(Car::getName)
                .collect(Collectors.toList());
    }

    private static int getMaxPosition(List<Car> cars) {
        if (cars.isEmpty()) {
            return 0;
        }
        // cars 리스트에서 가장 큰 position 값을 찾습니다.
        return Collections.max(cars.stream()
                .map(Car::getPosition)
                .collect(Collectors.toList()));
    }
}
