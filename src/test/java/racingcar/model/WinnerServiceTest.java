package racingcar.model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

class WinnerServiceTest {

    private WinnerService winnerService;

    /**
     * WinnerService는 Car의 getPosition()만 필요로 하므로,
     * 테스트용 Stub Car를 만들어 원하는 위치 값을 설정합니다.
     */
    class TestCar extends Car {
        private int testPosition;

        TestCar(String name, int position) {
            super(name); // 이름 유효성 검사는 Car가 하도록 둠
            this.testPosition = position;
        }

        @Override
        public int getPosition() {
            return testPosition;
        }
    }

    @BeforeEach
    void setUp() {
        winnerService = new WinnerService();
    }

    @DisplayName("단독 우승자를 정확히 찾는다")
    @Test
    void findWinner_single() {
        // given
        List<Car> cars = Arrays.asList(
                new TestCar("pobi", 5),
                new TestCar("woni", 3),
                new TestCar("jun", 4)
        );

        // when
        List<String> winners = winnerService.findWinners(cars);

        // then
        assertThat(winners).containsExactly("pobi");
    }

    @DisplayName("공동 우승자를 정확히 찾는다")
    @Test
    void findWinner_multiple() {
        // given
        List<Car> cars = Arrays.asList(
                new TestCar("pobi", 5),
                new TestCar("woni", 3),
                new TestCar("jun", 5)
        );

        // when
        List<String> winners = winnerService.findWinners(cars);

        // then
        assertThat(winners).containsExactlyInAnyOrder("pobi", "jun"); // 순서는 중요하지 않음
    }

    @DisplayName("모든 자동차의 위치가 0일 경우 모두 우승자이다")
    @Test
    void findWinner_allZero() {
        // given
        List<Car> cars = Arrays.asList(
                new TestCar("pobi", 0),
                new TestCar("woni", 0),
                new TestCar("jun", 0)
        );

        // when
        List<String> winners = winnerService.findWinners(cars);

        // then
        assertThat(winners).containsExactlyInAnyOrder("pobi", "woni", "jun");
    }

    @DisplayName("자동차가 없는 빈 리스트일 경우 빈 리스트를 반환한다")
    @Test
    void findWinner_emptyList() {
        // given
        List<Car> cars = List.of();

        // when
        List<String> winners = winnerService.findWinners(cars);

        // then
        assertThat(winners).isEmpty();
    }
}