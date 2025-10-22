package racingcar.domain;

import java.util.List;
import java.util.stream.Collectors;
import camp.nextstep.edu.missionutils.Randoms;

public class RacingGame {
  private final List<Car> cars;
  private final int tryCount;

  public RacingGame(List<String> carNames, int tryCount) {
    this.cars = carNames.stream()
        .map(Car::new)
        .collect(Collectors.toList());
    this.tryCount = tryCount;
  }

  // 경주 진행
  public void race() {
    for (int i = 0; i < tryCount; i++) {
      moveCars();
    }
  }

  // 각 레이싱 카 이동
  private void moveCars() {
    for (Car car : cars) {
      int randomNumber = Randoms.pickNumberInRange(0, 9);
      car.move(randomNumber);
    }
  }
}
