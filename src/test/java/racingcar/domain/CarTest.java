package racingcar.domain;

import org.junit.jupiter.api.Test;
import static org.assertj.core.api.Assertions.*;

class CarTest {

  @Test
  void 자동차_생성_성공() {
    // given & when & then
    assertThatCode(() -> new Car("pobi"))
        .doesNotThrowAnyException();
  }

  @Test
  void 자동차_이름이_5자_초과면_예외발생() {
    // given & when & then
    assertThatThrownBy(() -> new Car("abcdef"))
        .isInstanceOf(IllegalArgumentException.class);
  }

  @Test
  void 자동차_전진_기능() {
    // given
    Car car = new Car("pobi");

    // when
    car.moveForward();

    // then
    assertThat(car.getPosition()).isEqualTo(1);
  }

  @Test
  void 자동차_이름_반환() {
    // given
    String expectedName = "pobi";
    Car car = new Car(expectedName);

    // when & then
    assertThat(car.getName()).isEqualTo(expectedName);
  }

  @Test
  void 자동차_초기_위치는_0() {
    // given & when
    Car car = new Car("pobi");

    // then
    assertThat(car.getPosition()).isEqualTo(0);
  }

  @Test
  void 자동차_여러번_전진() {
    // given
    Car car = new Car("pobi");

    // when
    car.moveForward();
    car.moveForward();
    car.moveForward();

    // then
    assertThat(car.getPosition()).isEqualTo(3);
  }

  @Test
  void 자동차_이름_경계값_테스트() {
    // given & when & then
    assertThatCode(() -> new Car("12345")) // 5자 정확히
        .doesNotThrowAnyException();

    assertThatCode(() -> new Car("")) // 빈 문자열
        .doesNotThrowAnyException();

    assertThatCode(() -> new Car("a")) // 1자
        .doesNotThrowAnyException();
  }
}