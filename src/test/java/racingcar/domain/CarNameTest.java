package racingcar.domain;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class CarNameTest {

    @Test
    @DisplayName("자동차 이름을 정상적으로 생성할 수 있다")
    void 이름_생성() {
        String name = "lion";

        CarName car = CarName.from(name);

        assertThat(car.getName()).isEqualTo("lion");
    }

    @Test
    @DisplayName("자동차의 이름이 5자를 초과할 수 없다")
    void 다섯_글자_초과_검증() {
        String name = "여섯글자이름";

        assertThatThrownBy(() -> CarName.from(name))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    @DisplayName("쉼표로 구분된 문자열을 CarName 리스트로 변환한다")
    void CarName_리스트_반환() {
        String name = "sia,korea,lion";
        List<CarName> carNames = CarName.createListFromInput(name);

        assertThat(carNames).hasSize(3);
        assertThat(carNames.get(0).getName()).isEqualTo("sia");
        assertThat(carNames.get(1).getName()).isEqualTo("korea");
        assertThat(carNames.get(2).getName()).isEqualTo("lion");
    }

    @Test
    @DisplayName("이름 앞뒤 공백을 제거한다")
    void 공백_제거_처리() {
        String name = " sia , korea,lion ";
        List<CarName> carNames = CarName.createListFromInput(name);

        assertThat(carNames).hasSize(3);
        assertThat(carNames.get(0).getName()).isEqualTo("sia");
        assertThat(carNames.get(1).getName()).isEqualTo("korea");
        assertThat(carNames.get(2).getName()).isEqualTo("lion");
    }

    @Test
    @DisplayName("null 이름은 예외 발생한다")
    void null_예외_처리() {
        assertThatThrownBy(() -> CarName.from(null))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    @DisplayName("빈 문자열 이름은 예외 발생한다")
    void 빈문자열_예외_처리() {
        assertThatThrownBy(() -> CarName.from(""))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    @DisplayName("중복된 이름은 예외 발생한다.")
    void 중복_이름_예외_처리() {
        String input = "lion, lion,sia";
        assertThatThrownBy(() -> CarName.createListFromInput(input))
                .isInstanceOf(IllegalArgumentException.class);
    }
}