package racingcar.domain;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import racingcar.domain.exception.CarNameLengthExceededException;
import racingcar.domain.exception.EmptyCarNameException;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;
import static org.assertj.core.api.AssertionsForClassTypes.assertThatThrownBy;

public class CarTest {
    @Test
    @DisplayName("올바른 이름으로 Car 객체가 정상적으로 생성된다")
    void createCar_success() {
        Car car = new Car("pobi");

        assertThat(car.getName()).isEqualTo("pobi");
        assertThat(car.getStep()).isZero();
    }

    @Test
    @DisplayName("자동차 이름이 null 또는 공백이면 EmptyCarNameException이 발생한다")
    void createCar_withEmptyName_throwsException() {
        assertThatThrownBy(() -> new Car(null))
                .isInstanceOf(EmptyCarNameException.class);

        assertThatThrownBy(() -> new Car(" "))
                .isInstanceOf(EmptyCarNameException.class);
    }

    @Test
    @DisplayName("자동차 이름이 5자를 초과하면 CarNameLengthExceededException이 발생한다")
    void createCar_withLongName_throwsException() {
        assertThatThrownBy(() -> new Car("abcdef"))
                .isInstanceOf(CarNameLengthExceededException.class)
                .hasMessageContaining("자동차 이름은 5자 이하만 가능합니다");
    }

    @Test
    @DisplayName("랜덤 숫자가 4 이상이면 자동차가 전진한다")
    void move_whenRandomNumberIsGreaterOrEqualThan4_movesForward() {
        Car car = new Car("pobi");

        car.move(4);
        assertThat(car.getStep()).isEqualTo(1);

        car.move(9);
        assertThat(car.getStep()).isEqualTo(2);
    }

    @Test
    @DisplayName("랜덤 숫자가 4 미만이면 자동차가 전진하지 않는다")
    void move_whenRandomNumberIsLessThan4_doesNotMove() {
        Car car = new Car("pobi");

        car.move(3);
        assertThat(car.getStep()).isEqualTo(0);

        car.move(0);
        assertThat(car.getStep()).isEqualTo(0);
    }
}
