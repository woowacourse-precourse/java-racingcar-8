package racingcar;


import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import racingcar.model.Car;

class CarTest {

  @Test
  @DisplayName("전진 메서드 테스트 4 이상일 때")
  void run() {
    String carName = "test";
    Car car = new Car(carName);

    car.run(4);

    Assertions.assertThat(car.getForwardCount()).isEqualTo(1);
  }

  @Test
  @DisplayName("전진 메서드 테스트 3 이하일 때")
  void stop() {
    String carName = "test";
    Car car = new Car(carName);

    car.run(3);

    Assertions.assertThat(car.getForwardCount()).isEqualTo(0);
  }
}