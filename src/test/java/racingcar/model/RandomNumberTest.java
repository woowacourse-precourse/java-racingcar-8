package racingcar.model;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class RandomNumberTest {

    private record RandomNumberGenerator(int number) implements RandomNumber {
        @Override
            public boolean canMove() {
                return number >= 4;
            }
        }

    @Test
    @DisplayName("0~3 사이의 숫자에서는 전진하지 않는다")
    void doesNotMove() throws Exception {
        //given
        Car car = new Car("test");

        //when
        for (int i = 0; i <= 3; i++) {
            car.move(new RandomNumberGenerator(i));
        }

        //then
        assertThat(car.getPosition()).isZero();
    }

    @Test
    @DisplayName("4~9 사이의 숫자에서는 전진한다")
    void move() throws Exception {
        //given
        Car car = new Car("test");

        //when
        for (int i = 4; i <= 9; i++) {
            car.move(new RandomNumberGenerator(i));
        }

        //then
        assertThat(car.getPosition()).isEqualTo(6);
    }
}