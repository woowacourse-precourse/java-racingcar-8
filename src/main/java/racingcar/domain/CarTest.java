package racingcar.domain;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

// Car의 attemptMove()는 Randoms에 의존하므로 테스트하기 어렵습니다.
// 이 미션에서는 보통 Randoms를 사용하는 로직을 제외한
// 핵심 도메인 로직(이름 검증, 우승자 판별 등)을 테스트합니다.

class CarTest {

    @Test
    @DisplayName("자동차 이름이 5자를 초과하면 예외가 발생한다.")
    void createCar_With_Long_Name_Should_Throw_Exception() {
        // given
        String longName = "porsche"; // 6자

        // when & then
        assertThatThrownBy(() -> new Car(longName))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("5자 이하");
    }

    @Test
    @DisplayName("자동차 이름이 공백이면 예외가 발생한다.")
    void createCar_With_Blank_Name_Should_Throw_Exception() {
        // given
        String blankName = " ";

        // when & then
        assertThatThrownBy(() -> new Car(blankName))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("공백일 수 없습니다");
    }

    @Test
    @DisplayName("자동차 이름이 5자 이하일 경우 정상 생성된다.")
    void createCar_With_Valid_Name() {
        // given
        String validName = "pobi";

        // when
        Car car = new Car(validName);

        // then
        assertThat(car.getName()).isEqualTo(validName);
        assertThat(car.getPosition()).isEqualTo(0);
    }
}