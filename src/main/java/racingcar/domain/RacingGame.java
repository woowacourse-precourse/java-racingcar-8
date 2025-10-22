package racingcar.domain;

import java.util.List;
import java.util.stream.Collectors;
import camp.nextstep.edu.missionutils.Randoms;

public class RacingGame {
  private final List<Car> cars;

  public RacingGame(List<String> carNames) {
    this.cars = carNames.stream()
        .map(Car::new)
        .collect(Collectors.toList());
  }

  // 경주 진행
  public void race() {
    for (Car car : cars) {
      int randomNumber = Randoms.pickNumberInRange(0, 9);
      car.move(randomNumber);
    }
  }

  public List<Car> getCars() {
    return cars;
  }
}
