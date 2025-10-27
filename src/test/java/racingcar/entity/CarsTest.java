package racingcar.entity;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;
import org.junit.jupiter.api.Test;

class CarsTest {
    private static final Car CAR1 = new Car("test1", new Position(1));
    private static final Car CAR2 = new Car("test2", Position.ZERO);

    @Test
    void 자동차_전진_성공() {
        // given
        Cars value = new Cars(List.of(CAR1, CAR2));
        Cars pred = new Cars(List.of(new Car("test1", new Position(2)), new Car("test2", new Position(1))));

        // when
        value = value.run(car -> true);    // 2번 전진

        // then
        assertThat(value).isEqualTo(pred);
    }

    @Test
    void 자동차_한_대_전진() {
        //given
        Cars value = new Cars(List.of(CAR1, CAR2));
        Cars pred = new Cars(List.of(new Car("test1", new Position(2)), new Car("test2", new Position(0))));

        // when
        value = value.run(car -> car.equals(new Car("test1", new Position(1))));   //test1 한 번만 전진

        // then
        assertThat(value).isEqualTo(pred);
    }

    @Test
    void 자동차_우승_판독() {
        // given
        Cars value = new Cars(List.of(CAR1, CAR2));

        // when
        List<Car> winner = value.getWinner();
        // then
        assertThat(winner).contains(CAR1);
        assertThat(winner.size()).isEqualTo(1);
    }

    @Test
    void 다중_자동차_우승_판독() {
        // given
        Car a = new Car("test1", Position.ZERO);
        Car b = new Car("test2", Position.ZERO);
        Cars value = new Cars(List.of(a, b));

        // when
        List<Car> winner = value.getWinner();

        // then
        assertThat(winner)
                .contains(a)
                .contains(b);
        assertThat(winner.size()).isEqualTo(2);
    }

    @Test
    void 문자열로_변환() {
        // given
        Cars cars = new Cars(List.of(CAR1, CAR2));

        // when
        String value = cars.toString();

        // then
        assertThat(value).isEqualTo("test1 : -" + '\n' + "test2 : ");
    }

}