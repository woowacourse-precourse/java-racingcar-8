package racingcar.domain;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;

class CarTest {

    private Car car;

    @BeforeEach
    @DisplayName("자동차 객체 생성")
    void setUp() {
        car = new Car("pobi");
    }

    @Test
    @DisplayName("자동차 객체 생성 점검")
    void test_car_creation() {
        assertThat(car.getName()).isEqualTo("pobi");
        assertThat(car.getPosition()).isEqualTo(0);
    }

    @Test
    @DisplayName("무작위 값이 4 이상일 경우")
    void test_move_when_4_or_more() {
        car.move(4);
        assertThat(car.getPosition()).isEqualTo(1);
    }

    @Test
    @DisplayName("무작위 값이 3 이하일 경우")
    void test_stop_when_3_or_less() {
        car.move(3);
        assertThat(car.getPosition()).isEqualTo(0);
    }
}