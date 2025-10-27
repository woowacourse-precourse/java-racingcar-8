package racingcar.game;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import racingcar.domain.Car;
import java.util.Arrays;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

class WinnerFinderTest {

    private WinnerFinder winnerFinder;
    private List<Car> cars;

    @BeforeEach
    void setUp() {
        winnerFinder = new WinnerFinder();
        cars = Arrays.asList(
            new Car("pobi"),
            new Car("woni"),
            new Car("jun")
        );
    }

    @Test
    @DisplayName("1대만 최대 거리 - 단독 우승")
    void findWinners_SingleWinner() {
        // given
        cars.get(0).move(); // pobi 1칸 전진
        cars.get(0).move(); // pobi 2칸 전진
        // woni, jun은 전진하지 않음
        
        // when
        List<String> winners = winnerFinder.findWinners(cars);
        
        // then
        assertThat(winners).hasSize(1);
        assertThat(winners).containsExactly("pobi");
    }

    @Test
    @DisplayName("여러 대가 같은 최대 거리 - 공동 우승")
    void findWinners_MultipleWinners() {
        // given
        cars.get(0).move(); // pobi 1칸 전진
        cars.get(1).move(); // woni 1칸 전진
        // jun은 전진하지 않음
        
        // when
        List<String> winners = winnerFinder.findWinners(cars);
        
        // then
        assertThat(winners).hasSize(2);
        assertThat(winners).containsExactlyInAnyOrder("pobi", "woni");
    }

    @Test
    @DisplayName("모든 자동차가 같은 거리")
    void findWinners_AllSameDistance() {
        // given
        cars.get(0).move(); // pobi 1칸 전진
        cars.get(1).move(); // woni 1칸 전진
        cars.get(2).move(); // jun 1칸 전진
        
        // when
        List<String> winners = winnerFinder.findWinners(cars);
        
        // then
        assertThat(winners).hasSize(3);
        assertThat(winners).containsExactlyInAnyOrder("pobi", "woni", "jun");
    }

    @Test
    @DisplayName("최대 거리 : 0부터 시작하는 최대 거리 계산")
    void findWinners_ZeroDistance() {
        // given
        // 모든 자동차가 전진하지 않음 (position = 0)
        
        // when
        List<String> winners = winnerFinder.findWinners(cars);
        
        // then
        assertThat(winners).hasSize(3);
        assertThat(winners).containsExactlyInAnyOrder("pobi", "woni", "jun");
    }

    @Test
    @DisplayName("우승자 리스트: 우승자 목록 반환 확인")
    void findWinners_WinnerListReturned() {
        // given
        cars.get(0).move(); // pobi 1칸 전진
        cars.get(0).move(); // pobi 2칸 전진
        cars.get(1).move(); // woni 1칸 전진
        
        // when
        List<String> winners = winnerFinder.findWinners(cars);
        
        // then
        assertThat(winners).isNotNull();
        assertThat(winners).isNotEmpty();
        assertThat(winners).contains("pobi");
        assertThat(winners).doesNotContain("woni");
        assertThat(winners).doesNotContain("jun");
    }
}
