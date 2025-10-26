package racingcar.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import racingcar.model.Car;

class CarTest {

    @Test
    @DisplayName("자동차 이름이 5자 이하일 때 정상 생성된다")
    void createCarWithValidName() {
        // given
        String name = "pobi";

        // when
        Car car = new Car(name);

        // then
        assertThat(car.getName()).isEqualTo(name);
        assertThat(car.getPosition()).isZero();
    }

    @Test
    @DisplayName("자동차 이름이 5자일 때 정상 생성된다")
    void createCarWithFiveCharacterName() {
        // given
        String name = "abcde";

        // when
        Car car = new Car(name);

        // then
        assertThat(car.getName()).isEqualTo(name);
    }

    @Test
    @DisplayName("자동차 이름이 6자 이상일 때 예외가 발생한다")
    void createCarWithInvalidName() {
        // given
        String name = "abcdef";

        // when & then
        assertThatThrownBy(() -> new Car(name))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("자동차 이름은 5자 이하여야 합니다.");
    }

    @Test
    @DisplayName("자동차 이름이 비어있을 때 예외가 발생한다")
    void createCarWithEmptyName() {
        // given
        String name = "";

        // when & then
        assertThatThrownBy(() -> new Car(name))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("자동차 이름은 비어있을 수 없습니다.");
    }

    @Test
    @DisplayName("자동차 이름이 null일 때 예외가 발생한다")
    void createCarWithNullName() {
        // when & then
        assertThatThrownBy(() -> new Car(null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("자동차 이름은 비어있을 수 없습니다.");
    }

    @Test
    @DisplayName("자동차 상태 문자열이 올바르게 출력된다")
    void getStatusString() {
        // given
        Car car = new Car("pobi");

        // when
        String status = car.getStatusString();

        // then
        assertThat(status).isEqualTo("pobi : ");
    }
}
