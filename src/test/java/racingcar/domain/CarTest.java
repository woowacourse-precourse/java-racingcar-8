package racingcar.domain;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;
import org.junit.jupiter.api.Test;

class CarTest {
    @Test
    void 자동차_객체_생성_확인() {
        Car car = new Car("hwan2");
        assertThat(car.getPosition()).isEqualTo(0);
    }

    @Test
    void 자동차_전진_확인() {
        Car car = new Car("hwan2");
        car.moveOrStop(5);
        assertThat(car.getPosition()).isEqualTo(1);
    }

    @Test
    void 자동차_정지_확인() {
        Car car = new Car("hwan2");
        car.moveOrStop(1);
        assertThat(car.getPosition()).isEqualTo(0);
    }

    @Test
    void 우승자_확인() {
        Car hwan2 = new Car("hwan2", 3);
        Car pobi = new Car("pobi", 5);
        Car jun = new Car("jun", 1);

        List<Car> cars = List.of(hwan2, pobi, jun);
        int winnerPosition = cars.stream()
                .map(Car::getPosition)
                .max(Integer::compareTo)
                .orElse(0);

        assertThat(hwan2.isWinner(winnerPosition)).isFalse();
        assertThat(pobi.isWinner(winnerPosition)).isTrue();
        assertThat(jun.isWinner(winnerPosition)).isFalse();
    }
}
