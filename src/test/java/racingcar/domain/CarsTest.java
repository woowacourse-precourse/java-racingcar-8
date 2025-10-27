package racingcar.domain;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.*;

@DisplayName("Cars 우승자 로직")
class CarsTest {

    @Test
    @DisplayName("단독 우승자")
    void singleWinner() {
        // Given
        Car pobi = new Car("pobi");
        Car woni = new Car("woni");
        MoveStrategy always = () -> true;
        MoveStrategy never = () -> false;

        // When
        pobi.moveIf(always);
        woni.moveIf(never);

        // Then
        Cars cars = new Cars(List.of(pobi, woni));
        assertThat(cars.winners()).containsExactly("pobi");
    }

    @Test
    @DisplayName("공동 우승자")
    void multipleWinners() {
        Car pobi = new Car("pobi");
        Car jun = new Car("jun");
        MoveStrategy always = () -> true;

        pobi.moveIf(always);
        jun.moveIf(always);

        Cars cars = new Cars(List.of(pobi, jun));
        assertThat(cars.winners()).containsExactlyInAnyOrder("pobi", "jun");
    }

    @Test
    @DisplayName("여러 턴 진행 후 최고점 동률이면 공동 우승")
    void tieAfterMultipleTicks() {
        Car a = new Car("a");
        Car b = new Car("b");
        MoveStrategy always = () -> true;

        a.moveIf(always); a.moveIf(always);
        b.moveIf(always); b.moveIf(always);

        Cars cars = new Cars(List.of(a, b));
        assertThat(cars.winners()).hasSize(2).contains("a", "b");
    }
}
