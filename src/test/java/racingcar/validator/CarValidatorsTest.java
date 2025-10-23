package racingcar.validator;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.Map;
import java.util.stream.Collectors;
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
        Map<String, Car> carNames1 =
                Map.of("후후", new Car.Builder().name("후후").build(), "히히", new Car.Builder().name("히히").build());
        Map<String, Car> carNames2 = IntStream.range(0, 101).boxed().collect(
                Collectors.toMap(i -> "차" + i, i -> new Car.Builder().name("차" + i).build()));
        assertThat(CarValidators.checkNameCount(carNames1)).isTrue();
        assertThatThrownBy(() -> CarValidators.checkNameCount(carNames2)).isInstanceOf(IllegalArgumentException.class);
    }
}