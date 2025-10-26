package racingcar.domain;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class CarsTest {

    private Cars cars;

    @BeforeEach
    void setUp() {
        cars = new Cars(List.of(
                new Car("pobi"),
                new Car("woni"),
                new Car("jun")
        ));
    }

    @Test
    @DisplayName("모든 자동차를 한 번씩 이동시킨다")
    void moveAll_movesEveryCarOnce() {
        cars.moveAll(new StubMoveStrategy(true));

        List<Car> result = cars.getCars();
        assertEquals(1, result.get(0).getPosition());
        assertEquals(1, result.get(1).getPosition());
        assertEquals(1, result.get(2).getPosition());
    }

    @Test
    @DisplayName("최대 위치값을 반환한다")
    void maxPosition_returnsMax() {
        cars.getCars().get(0).move(new StubMoveStrategy(true));
        cars.getCars().get(2).move(new StubMoveStrategy(true));
        assertEquals(1, cars.maxPosition());
    }

    @Test
    @DisplayName("가장 멀리 간 자동차가 우승한다(단독 우승)")
    void winners_singleWinner_whenOneCarGoesFarthest() {
        cars.getCars().get(0).move(new StubMoveStrategy(true));
        cars.getCars().get(0).move(new StubMoveStrategy(true));
        cars.getCars().get(1).move(new StubMoveStrategy(true));

        List<String> winners = cars.findWinners();

        assertEquals(List.of("pobi"), winners);
    }

    @Test
    @DisplayName("가장 멀리 간 자동차가 우승한다(공동 우승 가능)")
    void winners_multipleWinners_whenTieOnMaxPosition() {
        cars.getCars().get(0).move(new StubMoveStrategy(true));
        cars.getCars().get(2).move(new StubMoveStrategy(true));

        List<String> winners = cars.findWinners();

        assertEquals(List.of("pobi", "jun"), winners);
    }

    @Test
    @DisplayName("자동차가 한 대도 없으면 예외가 발생한다")
    void cars_mustNotBeEmpty() {
        assertThrows(IllegalArgumentException.class, () -> new Cars(List.of()));
    }

}
