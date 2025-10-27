package racingcar.domain;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.*;

@DisplayName("Cars 단위 테스트")
class CarsTest {

    @Test
    @DisplayName("단독 우승자 판별")
    void 단독_우승자_판별() {
        Car a = new Car("a");
        Car b = new Car("b");
        Car c = new Car("c");

        a.move(4); a.move(4); a.move(4);
        b.move(4);
        c.move(4); c.move(4);

        Cars cars = new Cars(List.of(a, b, c));
        List<String> winners = cars.findRaceWinners();

        assertThat(winners).containsExactly("a");
    }

    @Test
    @DisplayName("공동 우승자 판별")
    void 공동_우승자_판별() {
        Car a = new Car("pobi");
        Car b = new Car("jun");
        Car c = new Car("woni");

        a.move(4); a.move(4);
        b.move(4); b.move(4);
        c.move(4);

        Cars cars = new Cars(List.of(a, b, c));
        List<String> winners = cars.findRaceWinners();

        assertThat(winners).containsExactlyInAnyOrder("pobi", "jun");
    }

    @Test
    @DisplayName("아무도 이동하지 않으면 모두 우승자로 판단")
    void 모두_이동하지_않으면_모두_우승자() {
        Car a = new Car("x");
        Car b = new Car("y");

        Cars cars = new Cars(List.of(a, b));
        List<String> winners = cars.findRaceWinners();

        assertThat(winners).containsExactlyInAnyOrder("x", "y");
    }
}
