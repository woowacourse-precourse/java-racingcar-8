package racingcar.domain;

import camp.nextstep.edu.missionutils.Randoms;
import java.util.List;
import java.util.stream.Collectors;
import racingcar.io.Output;

public class Cars {

    private final List<Car> cars;

    public Cars(List<String> carNames) {
        this.cars = carNames.stream()
                .map(Car::new)
                .collect(Collectors.toList());
    }

    public void moveAll() {
        for (Car car : cars) {
            car.move(Randoms.pickNumberInRange(0, 9));
        }
    }

    public void race(int tryCount) {
        for (int i = 0; i < tryCount; i++) {
            moveAll();
            Output.printRoundResult(cars);
        }
    }

    public String getWinners() {
        int maxScore = cars.stream()
                .mapToInt(Car::getScore)
                .max()
                .orElse(0);

        return cars.stream()
                .filter(car -> car.getScore() == maxScore)
                .map(Car::getName)
                .collect(Collectors.joining(", "));
    }

    // 테스트 코드에서 사용하기 위해 생성
    public List<Car> getCars() {
        return cars;
    }
}
