package racingcar.domain;

import camp.nextstep.edu.missionutils.Randoms;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

public class Cars {
  private final List<Car> cars;

  public Cars(List<String> names) {
    if (names == null || names.isEmpty()) {
      throw new IllegalArgumentException("자동차는 최소 1대 이상이어야 합니다.");
    }
    this.cars = names.stream()
        .map(Car::new)
        .collect(Collectors.toUnmodifiableList());
  }

  private Cars(List<Car> cars, boolean copy) {
    this.cars = Collections.unmodifiableList(new ArrayList<>(cars));
  }

  public List<Car> asList() {
    return cars;
  }

  public Cars moveRound() {
    List<Car> moved = new ArrayList<>(cars.size());
    for (Car c : cars) {
      int r = Randoms.pickNumberInRange(0, 9);
      moved.add(c.moveIf(r));
    }
    return new Cars(moved, true);
  }

  public int maxPosition() {
    return cars.stream().mapToInt(Car::position).max().orElse(0);
  }

  public List<String> winners() {
    int max = maxPosition();
    return cars.stream()
        .filter(c -> c.position() == max)
        .map(Car::name)
        .collect(Collectors.toList());
  }
}