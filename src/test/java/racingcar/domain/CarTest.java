package racingcar.domain;

import static org.assertj.core.api.Assertions.*;

import java.util.Collections;
import java.util.List;
import org.junit.jupiter.api.Test;

class CarTest {

    @Test
    void 차는_4이상부터_움직임() {
        Car car = new Car("유어진");
        car.tryDash(4);
        assertThat(car.getDashStatus())
                .isEqualTo(1);
    }

    @Test
    void 차는_4미만부터_안움직임() {
        Car car = new Car("유어진");
        car.tryDash(3);
        assertThat(car.getDashStatus())
                .isEqualTo(0);
    }

    @Test
    void 차끼리_비교() {
        Car car1 = new Car("유어진");
        Car car2 = new Car("오찬욱");

        car1.tryDash(5);
        car1.tryDash(5);
        car2.tryDash(5);

        List<Car> cars = List.of(car1, car2);

        Car winner = Collections.max(cars);

        assertThat(winner)
                .isEqualTo(car1);
    }

    @Test
    void 전진거리가_같을_경우() {
        Car car1 = new Car("유어진");
        Car car2 = new Car("오찬욱");

        car1.tryDash(5);
        car2.tryDash(5);

        List<Car> cars = List.of(car1, car2);

        Car winner = Collections.max(cars);

        // 점수가 같을 경우에는 max값을 교체하지 않음
        // 그러므로 우승 가능 점수를 추출하여 필터링 진행
        assertThat(winner)
                .isEqualTo(car1);
    }

    @Test
    void 차_투스트링_테스트() {
        Car car = new Car("유어진");
        car.tryDash(9);
        car.tryDash(9);
        car.tryDash(9);

        assertThat(car.toString())
                .isEqualTo("유어진 : ---");
    }
}