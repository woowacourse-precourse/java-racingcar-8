package racingcar.model;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import racingcar.util.NumberGenerator;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class RaceTest {

    // 결정적 입력을 위해 사용하는 간단한 스텁
    static class StubNumberGenerator implements NumberGenerator {
        private final int[] values;
        private int index = 0;

        StubNumberGenerator(int... values) {
            this.values = values;
        }

        @Override
        public int next() {
            return values[index++ % values.length];
        }
    }

    @Test
    @DisplayName("생성자: 전달된 이름 리스트로 Car가 생성된다")
    void constructor_success_createsCarsFromNames() {
        List<String> names = List.of("pobi", "crong", "honux");

        Race race = new Race(names, new StubNumberGenerator(0));

        List<Car> cars = race.getCars();
        assertEquals(3, cars.size());
        assertEquals("pobi", cars.get(0).getName());
        assertEquals("crong", cars.get(1).getName());
        assertEquals("honux", cars.get(2).getName());
    }

    @Test
    @DisplayName("raceOnce: 4 이상만 전진한다")
    void raceOnce_movesOnlyCarsAtOrAboveThreshold() {
        Race race = new Race(
                List.of("pobi", "crong", "honux"),
                new StubNumberGenerator(5, 3, 9)
        );

        race.raceOnce();

        List<Car> cars = race.getCars();
        assertEquals(1, cars.get(0).getPosition(), "pobi는 이동해야 함");
        assertEquals(0, cars.get(1).getPosition(), "crong은 이동하지 않아야 함");
        assertEquals(1, cars.get(2).getPosition(), "honux는 이동해야 함");
    }

    @Test
    @DisplayName("getWinners: 최고 위치인 자동차 이름만 반환한다 (공동 우승 포함)")
    void getWinners_success_returnsCarsWithMaxPosition() {
        Race race = new Race(
                List.of("pobi", "crong", "honux"),
                new StubNumberGenerator(5, 4, 6, 8, 2, 9)
        );

        race.raceOnce();
        race.raceOnce();

        List<String> winners = race.getWinners();
        assertEquals(List.of("pobi", "honux"), winners);
    }

    @Test
    @DisplayName("getWinners: 모두 0이면 전원 공동 우승을 반환한다")
    void getWinners_allZero_returnsAll() {
        Race race = new Race(
                List.of("pobi", "crong"),
                new StubNumberGenerator(0, 0)
        );

        race.raceOnce();

        List<String> winners = race.getWinners();
        assertEquals(List.of("pobi", "crong"), winners);
    }
}
