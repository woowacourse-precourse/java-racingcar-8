package racingcar.domain;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.assertj.core.api.Assertions.assertThat;

@DisplayName("Car 테스트")
public class CarTest {

    @Test
    @DisplayName("자동차 생성 시 초기 위치는 0")
    void createCar_초기위치0() {
        String name = "pobi";
        
        Car car = new Car(name);
        
        assertThat(car.getPosition()).isEqualTo(0);
        assertThat(car.getName()).isEqualTo(name);
    }

    @Test
    @DisplayName("자동차 이동 시 위치는 1 증가")
    void move_위치증가() {
        String name = "pobi";
        Car car = new Car(name);
        car.move();
        assertThat(car.getPosition()).isEqualTo(1);
        assertThat(car.getPositionString()).isEqualTo("-");
    }

    @Test
    @DisplayName("자동차 여러번 이동")
    void move_여러번이동() {
        String name = "pobi";
        Car car = new Car(name);
        car.move();
        car.move();
        car.move();
        assertThat(car.getPosition()).isEqualTo(3);
        assertThat(car.getPositionString()).isEqualTo("---");
    }
}
