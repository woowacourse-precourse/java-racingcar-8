package racingcar.model;

import org.junit.jupiter.api.Test;
import racingcar.exception.CarException;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.AssertionsForClassTypes.assertThatThrownBy;

class CarTest {

    @Test
    void 숫자가_4이상이면_앞으로_한_칸_이동한다() {
        Car car = Car.from("러셀");
        car.tryMove(4);
        assertThat(car.getPosition()).isEqualTo(1);
    }

    @Test
    void 숫자가_4미만이면_위치를_유지한다() {
        Car car = Car.from("러셀");
        int beforePosition = car.getPosition();
        car.tryMove(3);
        assertThat(car.getPosition()).isEqualTo(beforePosition);
    }

    @Test
    void 주어진_위치와_자동차의_현재_위치가_같다면_true_반환해야_한다() {
        Car car = Car.from("러셀");
        int givenPosition = 0;
        assertThat(car.isSamePosition(givenPosition)).isTrue();
    }

    @Test
    void 주어진_위치와_자동차의_현재_위치가_다르다면_false_반환해야_한다() {
        Car car = Car.from("러셀");
        int givenPosition = 1;
        assertThat(car.isSamePosition(givenPosition)).isFalse();
    }

    @Test
    void 자동차의_이름이_비어있으면_예외가_발생해야_한다() {
        assertThatThrownBy(() -> Car.from(""))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(CarException.NAME_CANNOT_BE_BLANK.getErrorMessage());
    }

    @Test
    void 자동차의_이름이_null이면_예외가_발생해야_한다() {
        assertThatThrownBy(() -> Car.from(null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(CarException.NAME_CANNOT_BE_BLANK.getErrorMessage());
    }

    @Test
    void 자동차의_이름이_5글자를_초과하면_예외가_발생해야_한다() {
        assertThatThrownBy(() -> Car.from("루이스해밀턴"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(String.format(CarException.NAME_CANNOT_EXCEED_MAX_LENGTH.getErrorMessage(),5));
    }

    @Test
    void 자동차의_이름이_한글이나_알파벳이_아니면_예외가_발생해야_한다() {
        assertThatThrownBy(() -> Car.from("^_^"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(CarException.NAME_CONTAINS_INVALID_CHARACTERS.getErrorMessage());
    }
}
