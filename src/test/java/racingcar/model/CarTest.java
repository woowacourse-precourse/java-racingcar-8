package racingcar.model;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class CarTest {

    @DisplayName("이름 유효성 검사 (1자 미만, 5자 초과) 시 예외 발생")
    @ParameterizedTest
    @ValueSource(strings = {"", " ", "  ", "javaji"}) // 0자, 공백(trim후 0자), 6자
    void validateName_invalid(String invalidName) {
        // when & then
        assertThatThrownBy(() -> new Car(invalidName))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("[ERROR] 자동차 이름은 1자 이상 5자 이하만 가능합니다.");
    }

    @DisplayName("이름 유효성 검사 (1~5자) 통과")
    @ParameterizedTest
    @ValueSource(strings = {"pobi", "j", "woni"}) // 4자, 1자, 4자
    void validateName_valid(String validName) {
        // when
        Car car = new Car(validName);
        // then
        assertThat(car.getName()).isEqualTo(validName);
    }

    @DisplayName("이름에 공백이 있어도 trim 처리 후 1~5자면 생성 성공")
    @Test
    void validateName_withWhitespace() {
        Car car = new Car("  pobi  ");
        assertThat(car.getName()).isEqualTo("pobi");
    }

    @DisplayName("MoveStrategy가 true를 반환하면 position이 1 증가한다")
    @Test
    void move_whenStrategyIsMovable() {
        // given
        Car car = new Car("pobi");
        MoveStrategy alwaysMoveStrategy = () -> true; // 항상 움직이는 전략 (Stub)

        // when
        car.move(alwaysMoveStrategy);

        // then
        assertThat(car.getPosition()).isEqualTo(1);
    }

    @DisplayName("MoveStrategy가 false를 반환하면 position이 변하지 않는다")
    @Test
    void move_whenStrategyIsNotMovable() {
        // given
        Car car = new Car("pobi");
        MoveStrategy alwaysStopStrategy = () -> false; // 항상 멈추는 전략 (Stub)

        // when
        car.move(alwaysStopStrategy);

        // then
        assertThat(car.getPosition()).isEqualTo(0);
    }
}