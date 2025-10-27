package racingcar;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@DisplayName("우승자 판별 테스트")
class WinnerTest {

    @Test
    @DisplayName("단독 우승자 검증")
    void singleWinner() {
        Car pobi = new Car("pobi");
        Car jun = new Car("jun");
        pobi.moveIfCanAdvance(5); // 전진
        Cars cars = new Cars(List.of(pobi, jun));

        List<Car> winners = cars.findWinners();
        assertThat(winners).extracting(Car::name).containsExactly("pobi");
    }

    @Test
    @DisplayName("공동 우승자 검증")
    void multipleWinners() {
        Car pobi = new Car("pobi");
        Car jun = new Car("jun");
        pobi.moveIfCanAdvance(4);
        jun.moveIfCanAdvance(4);
        Cars cars = new Cars(List.of(pobi, jun));

        List<Car> winners = cars.findWinners();
        assertThat(winners).extracting(Car::name).containsExactlyInAnyOrder("pobi", "jun");
    }

    @Test
    @DisplayName("모두 0칸 → 전원 우승")
    void allZeroDistanceAllWinners() {
        Car pobi = new Car("pobi");
        Car jun = new Car("jun");
        Cars cars = new Cars(List.of(pobi, jun));

        List<Car> winners = cars.findWinners();
        assertThat(winners).hasSize(2);
    }
}
