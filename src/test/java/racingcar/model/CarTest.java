package racingcar.model;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static camp.nextstep.edu.missionutils.test.Assertions.assertSimpleTest;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

public class CarTest {

    @Test
    @DisplayName("자동차 생성")
    void createCar() {
        Car car = new Car("young");

        assertThat(car.getName()).isEqualTo("young");
        assertThat(car.getPosition()).isEqualTo(0);
    }

    @Test
    @DisplayName("자동차 이동")
    void moveCar() {
        Car car = new Car("young");

        car.move();
        assertThat(car.getName()).isEqualTo("young");
        assertThat(car.getPosition()).isEqualTo(1);
    }

    @Test
    @DisplayName("예외 - 빈 이름으로 자동차 생성")
    void createCarWithEmptyName() {
        assertSimpleTest(() ->
                assertThatThrownBy(() -> new Car(""))
                        .isInstanceOf(IllegalArgumentException.class)
        );
    }

    @Test
    @DisplayName("예외 - null 이름으로 자동차 생성")
    void createCarWithNullName() {
        assertSimpleTest(() ->
                assertThatThrownBy(() -> new Car(null))
                        .isInstanceOf(IllegalArgumentException.class)
        );
    }

    @Test
    @DisplayName("예외 - 6글자 이상의 이름으로 자동차 생성")
    void createCarWithLongName() {
        assertSimpleTest(() ->
                assertThatThrownBy(() -> new Car("youngseo"))
                        .isInstanceOf(IllegalArgumentException.class)
        );
    }
}
