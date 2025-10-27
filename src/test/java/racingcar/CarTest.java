package racingcar;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.Test;
import racingcar.model.Car;

public class CarTest {

    @Test
    void 자동차는_이름을_가진다() {
        String name = "junho";
        Car car = new Car(name);
        assertThat(car.getName()).isEqualTo(name);
    }

    @Test
    void 자동차는_6글자_이상의_이름을_가질_수_없다() {
        assertThatThrownBy(() -> new Car("longName"))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void 자동차는_빈_이름을_가질_수_없다() {
        assertThatThrownBy(() -> new Car(""))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void 자동차는_초기_위치가_0이다() {
        Car car = new Car("jun");
        assertThat(car.getPosition()).isEqualTo(0);
    }

    @Test
    void 자동차는_4_이상일_경우_전진한다() {
        Car car = new Car("jun");
        car.move(4);
        assertThat(car.getPosition()).isEqualTo(1);
    }

    @Test
    void 자동차는_3_이하일_경우_대기한다() {
        Car car = new Car("jun");
        car.move(3);
        assertThat(car.getPosition()).isEqualTo(0);
    }

}
