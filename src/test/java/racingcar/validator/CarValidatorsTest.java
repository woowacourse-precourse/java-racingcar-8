package racingcar.validator;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.List;
import java.util.stream.IntStream;
import org.junit.jupiter.api.Test;
import racingcar.model.Car;

class CarValidatorsTest {
    @Test
    void isOverLength() {
        assertThat(CarValidators.checkOverLength("yoyo")).isTrue();
        assertThatThrownBy(() -> CarValidators.checkOverLength("abcdefg")).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void isValidCarName() {
        assertThat(CarValidators.checkName("내차️♥️")).isTrue();
        assertThat(CarValidators.checkName("내.차️.♥️")).isTrue();
        assertThat(CarValidators.checkName("내_차️_")).isTrue();
        assertThat(CarValidators.checkName("내~차️")).isTrue();
        assertThat(CarValidators.checkName("내-차️-🌟")).isTrue();
        assertThatThrownBy(() -> CarValidators.checkName("내!차!")).isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> CarValidators.checkName("내 차")).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void checkPlayCount() {
        assertThat(CarValidators.checkPlayCount(10)).isTrue();
        assertThat(CarValidators.checkPlayCount(100)).isTrue();
        assertThatThrownBy(() -> CarValidators.checkPlayCount(-1)).isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> CarValidators.checkPlayCount(0)).isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> CarValidators.checkPlayCount(501)).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void checkNameCount() {
        List<String> carNames1 = List.of("후후", "히히");
        List<String> carNames2 = IntStream.range(0, 101).mapToObj(i -> "차" + i).toList();
        assertThat(CarValidators.checkCarCount(carNames1)).isTrue();
        assertThatThrownBy(() -> CarValidators.checkCarCount(carNames2)).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void checkDuplication() {
        List<String> carNames1 = List.of("후후", "히히", "하하");
        List<String> carNames2 = List.of("후후", "히히", "후후");
        assertThat(CarValidators.checkDuplication(carNames1)).isTrue();
        assertThatThrownBy(() -> CarValidators.checkDuplication(carNames2))
                .isInstanceOf(IllegalArgumentException.class);
    }
}