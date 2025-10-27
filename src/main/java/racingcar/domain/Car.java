package racingcar.domain;

import java.util.Objects;

public final class Car {
  private final String name;
  private final int position;

  public Car(String name) {
    this(name, 0);
  }

  private Car(String name, int position) {
    if (name == null || name.isEmpty() || name.length() > 5) {
      throw new IllegalArgumentException("자동차 이름은 1~5자여야 합니다.");
    }
    this.name = name;
    this.position = position;
  }

  public String name() {
    return name;
  }

  public int position() {
    return position;
  }

  public Car moveIf(int random) {
    if (random >= 4) {
      return new Car(name, position + 1);
    }
    return this;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) return true;
    if (!(o instanceof Car)) return false;
    Car car = (Car) o;
    return position == car.position && name.equals(car.name);
  }

  @Override
  public int hashCode() {
    return Objects.hash(name, position);
  }
}