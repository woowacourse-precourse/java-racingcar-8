package racingcar.validator;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.List;
import java.util.stream.IntStream;
import org.junit.jupiter.api.Test;

class InputValidatorsTest {
    InputValidators validators = new InputValidators();

    @Test
    void isEmpty() {
        assertThat(validators.isNonEmpty("후후")).isTrue();
        assertThatThrownBy(() -> validators.isNonEmpty("")).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void isNumeric() {
        assertThat(validators.isNumeric("012")).isTrue();
        assertThat(validators.isNumeric("0")).isTrue();
        assertThat(validators.isNumeric("12")).isTrue();
        assertThatThrownBy(() -> validators.isNumeric("숫자12")).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void isOverLength() {
        assertThat(validators.isOverLength("yoyo")).isTrue();
        assertThatThrownBy(() -> validators.isOverLength("abcdefg")).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void isValidCarName() {
        assertThat(validators.isValidCarName("내차️♥️")).isTrue();
        assertThat(validators.isValidCarName("내.차️.♥️")).isTrue();
        assertThat(validators.isValidCarName("내_차️_")).isTrue();
        assertThat(validators.isValidCarName("내~차️")).isTrue();
        assertThat(validators.isValidCarName("내-차️-🌟")).isTrue();
        assertThatThrownBy(() -> validators.isValidCarName("내!차!")).isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> validators.isValidCarName("내 차")).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void checkPlayCount() {
        assertThat(validators.checkPlayCount(10)).isTrue();
        assertThat(validators.checkPlayCount(100)).isTrue();
        assertThatThrownBy(() -> validators.checkPlayCount(-1)).isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> validators.checkPlayCount(0)).isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> validators.checkPlayCount(501)).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void checkNameCount() {
        List<String> carNames1 = List.of("car1", "car2", "car3", "car4", "car5", "car6");
        List<String> carNames2 = IntStream.range(0, 101).mapToObj(i -> "car" + i).toList();
        assertThat(validators.checkNameCount(carNames1)).isTrue();
        assertThatThrownBy(() -> validators.checkNameCount(carNames2)).isInstanceOf(IllegalArgumentException.class);
    }
}