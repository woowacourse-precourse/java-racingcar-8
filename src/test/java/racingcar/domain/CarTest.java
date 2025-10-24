package racingcar.domain;

import camp.nextstep.edu.missionutils.test.NsTest;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;


import static camp.nextstep.edu.missionutils.test.Assertions.assertRandomNumberInRangeTest;
import static camp.nextstep.edu.missionutils.test.Assertions.assertSimpleTest;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatCode;
import static org.assertj.core.api.Assertions.assertThatThrownBy;


public class CarTest {

    @Nested
    @DisplayName("자동차 이름 유효성 검사")
    class NameValidation {

        @ParameterizedTest
        @ValueSource(strings = {"", " ", "Rolls-Royce", "Lamborghini"})
        @DisplayName("이름이 1자 미만 또는 5자 초과이면 예외가 발생한다")
        void nameLengthInvalid_createCar_throwsException(String invalidName) {
            assertThatThrownBy(() -> new Car(invalidName, new FixedEngine()))
                    .isInstanceOf(IllegalArgumentException.class);
        }

        @ParameterizedTest
        @ValueSource(strings = {"Kia", "Tesla", "Volvo", "Audi"})
        @DisplayName("유효한 이름이면 자동차 객체가 생성된다")
        public void nameValid_createCar_succeeds(String validName) {
            assertThatCode(() -> new Car(validName, new FixedEngine()))
                    .doesNotThrowAnyException();
        }
    }

    @Nested
    @DisplayName("자동차 이동")
    class Movement {

        @Test
        @DisplayName("이동 조건을 만족하면 전진하여 거리 +1 증가한다")
        void movableCondition_move_increasesDistance() {
            Car car = new Car("woo", new FixedEngine());

            car.move();

            assertThat(car.getDistance()).isEqualTo(1);
        }

        @Test
        @DisplayName("이동 조건을 만족하지 않으면 거리 변화가 없다")
        void immovableCondition_move_keepsDistance() {
            Car car = new Car("woo", new FixedEngine());
            car.move();

            assertThat(car.getDistance()).isEqualTo(0);
        }

        @Test
        @DisplayName("자동차 이름과 거리만큼 하이픈(-)을 출력 문자열로 반환한다")
        void validCar_toResultString_returnsDashedFormat() {
            Car car = new Car("woo", new FixedEngine());
            car.move();
            car.move();

            String result = car.toResultString();

            assertThat(result).isEqualTo("woo : --");
        }
    }
}

