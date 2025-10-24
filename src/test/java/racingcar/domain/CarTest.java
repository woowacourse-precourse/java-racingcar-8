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
}

