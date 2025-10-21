package racingcar.domain.car;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.NullAndEmptySource;
import org.junit.jupiter.params.provider.ValueSource;

class CarNameTest {

    @Test
    void 자동차_이름_객체_생성() {
        // given
        final String value = "pobi";

        // when
        final CarName name = new CarName(value);

        // then
        assertThat(name.getValue()).isEqualTo("pobi");
    }

    @Test
    void 자동차_이름이_같으면_같은_객체() {
        // given
        final String name = "pobi";

        // when
        final CarName carName1 = new CarName(name);
        final CarName carName2 = new CarName(name);

        // then
        assertThat(carName1).hasSameClassAs(carName2);
        assertThat(carName1.hashCode()).hasSameHashCodeAs(carName2.hashCode());
    }

    @NullAndEmptySource
    @ParameterizedTest(name = "입력: {0}")
    void 예외_자동차_이름이_NULL_또는_빈_값일_경우(final String input) {
        // when & then
        assertThatThrownBy(() -> new CarName(input))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @ValueSource(strings = {"가나다라마바", "abcdef", "123456"})
    @ParameterizedTest(name = "입력: {0}")
    void 예외_자동차_이름_길이가_5보다_긴_경우(final String input) {
        // when & then
        assertThatThrownBy(() -> new CarName(input))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("자동차 이름 길이가 5보다 길 수 없습니다.");
    }
}