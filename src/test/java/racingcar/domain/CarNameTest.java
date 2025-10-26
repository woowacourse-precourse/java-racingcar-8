package racingcar.domain;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class CarNameTest {

    @Test
    @DisplayName("자동차 이름을 정상적으로 생성할 수 있다")
    void 자동차_이름_생성() {
        String name = "lion";

        CarName car = CarName.from(name);

        assertThat(car.getName()).isEqualTo("lion");
    }

    @Test
    @DisplayName("자동차의 이름이 5자를 초과할 수 없다")
    void 이름_5자_초과_검증() {
        String name = "여섯글자이름";

        assertThatThrownBy(() -> CarName.from(name))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    @DisplayName("쉼표로 구분된 문자열을 CarName 리스트로 변환할 수 있다")
    void 이름_CarName_리스트_반환() {
        String name = "sia,korea,lion";
        List<CarName> carNames = CarName.createListFromInput(name);

        assertThat(carNames).hasSize(3);
        assertThat(carNames.get(0).getName()).isEqualTo("sia");
        assertThat(carNames.get(1).getName()).isEqualTo("korea");
        assertThat(carNames.get(2).getName()).isEqualTo("lion");
    }

    @Test
    @DisplayName("이름 앞뒤 공백을 제거한다")
    void 이름_공백_제거_처리() {
        String name = " sia , korea,lion ";
        List<CarName> carNames = CarName.createListFromInput(name);

        assertThat(carNames).hasSize(3);
        assertThat(carNames.get(0).getName()).isEqualTo("sia");
        assertThat(carNames.get(1).getName()).isEqualTo("korea");
        assertThat(carNames.get(2).getName()).isEqualTo("lion");
    }
}