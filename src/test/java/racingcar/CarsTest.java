package racingcar;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class CarsTest {

    @DisplayName("가장 많이 전진한 자동차가 하나일 경우 하나의 우승자를 반환한다.")
    @Test
    void findWinner_single() {
        Car pobi = new Car("pobi");
        pobi.move(5);
        pobi.move(5);
        pobi.move(5);

        Car woni = new Car("woni");
        woni.move(3);

        Cars cars = new Cars(List.of(pobi, woni));
        assertThat(cars.findWinnerNames()).containsExactly("pobi");
    }

    @DisplayName("가장 많이 전진한 자동차가 두개 이상일 경우 여러개의 우승자를 반환한다.")
    @Test
    void findWinner_multiple() {
        Car pobi = new Car("pobi");
        pobi.move(5);
        pobi.move(5);

        Car woni = new Car("woni");
        woni.move(5);
        woni.move(5);

        Cars cars = new Cars(List.of(pobi, woni));
        assertThat(cars.findWinnerNames()).containsExactly("pobi", "woni");
    }

    @DisplayName("한 라운드 진행 후 라운드 결과를 반환한다.")
    @Test
    void getRoundStatus() {
        Car pobi = new Car("pobi");
        pobi.move(5);
        pobi.move(5);
        pobi.move(5);

        Car woni = new Car("woni");
        woni.move(6);

        Cars cars = new Cars(List.of(pobi, woni));
        assertThat(cars.getRoundStatus()).containsExactly("pobi : ---", "woni : -");
    }
}
