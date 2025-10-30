package racingcar;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class CarTest {
    
    @DisplayName("4 이상이 값이 들어올 경우 한 칸 전진한다.")
    @Test
    void car_moveOverFour() {
        Car pobi = new Car("pobi");

        pobi.move(4);
        pobi.move(9);

        assertThat(pobi.getPosition()).isEqualTo(2);
    }

    @DisplayName("3 이하의 값이 둘어올 경우 움직이지 않는다.")
    @Test
    void car_stayUnderFour() {
        Car pobi = new Car("pobi");

        pobi.move(2);
        pobi.move(3);

        assertThat(pobi.getPosition()).isEqualTo(0);
    }

}
