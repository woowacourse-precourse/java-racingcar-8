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

  // 우승자 찾기
  public List<Car> findWinners() {
    // 최대 위치 찾기
    int maxPosition = findMaxPosition();

    return cars.stream()
        .filter(car -> car.getPosition() == maxPosition)
        .collect(Collectors.toList());
  }

  private int findMaxPosition() {
    return cars.stream()
        .mapToInt(Car::getPosition).max().orElse(0);
  }
}
