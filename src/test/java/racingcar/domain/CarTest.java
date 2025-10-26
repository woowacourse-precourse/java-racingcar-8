package racingcar.domain;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatCode;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

class CarTest {

    @ParameterizedTest
    @ValueSource(strings = {
            "pobi",     // 영어만
            "pobi7",    // 영어+숫자
            "777",      // 숫자만
            "포비",      // 한글만
    })
    @DisplayName("Car 생성 성공")
    void carTest(String name) {
        assertThatCode(() -> new Car(() -> true, name)).doesNotThrowAnyException();
    }

    @ParameterizedTest
    @ValueSource(strings = {
            " ",            // 이름 공백
            "pobipobi",     // 5자 초과
            "pob!",         // 특수문자
    })
    @DisplayName("Car 생성 실패 - 잘못된 이름")
    void carFailTest(String name) {
        assertThatThrownBy(() -> new Car(() -> true, name)).isExactlyInstanceOf(IllegalArgumentException.class);
    }

    @Test
    @DisplayName("전진 테스트")
    void tryToMoveTest() {
        // given
        Car car = new Car(() -> true, "pobi");

        // when
        car.tryToMove();

        // then
        assertThat(car.toString()).isEqualTo("pobi : -");
    }
}
