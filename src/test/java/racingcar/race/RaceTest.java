package racingcar.race;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import racingcar.car.Cars;
import racingcar.move.Move;
import racingcar.move.MoveForward;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class RaceTest {

    private final Move move = new MoveForward();
    private final Cars cars = new Cars(move);

    @Test
    @DisplayName("정상적인 숫자 입력 시 Race 객체가 생성된다")
    void validInputCreatesRaceObject() {
        Race race = new Race("3", cars);
        assertThat(race).isNotNull();
    }

    @Test
    @DisplayName("숫자가 아닌 값 입력 시 예외 발생")
    void nonIntegerThrowsException() {
        assertThatThrownBy(() -> new Race("abc", cars))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    @DisplayName("0 이하의 값 입력 시 예외 발생")
    void lessThanOneThrowsException() {
        assertThatThrownBy(() -> new Race("0", cars))
                .isInstanceOf(IllegalArgumentException.class);
    }
}