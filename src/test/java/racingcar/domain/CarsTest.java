package racingcar.domain;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

class CarsTest {

    @Test
    @DisplayName("가장 많이 전진한 자동차가 1대일 경우 단독 우승자로 반환한다.")
    void findWinners_single_winner() {
        // given
        Car pobi = Car.of("pobi"); // pos: 0
        pobi.moveForward(); // pos: 1
        pobi.moveForward(); // pos: 2

        Car woni = Car.of("woni"); // pos: 0
        woni.moveForward(); // pos: 1

        Car jun = Car.of("jun"); // pos: 0

        Cars cars = Cars.of(List.of(pobi, woni, jun));

        // when
        List<String> winners = cars.findWinnerNames();

        // then
        assertThat(winners).containsExactly("pobi");
    }

    @Test
    @DisplayName("가장 많이 전진한 자동차가 여러 대일 경우 공동 우승자로 모두 반환한다.")
    void findWinners_multiple_winners() {
        // given
        Car pobi = Car.of("pobi"); // pos: 0
        pobi.moveForward(); // pos: 1

        Car woni = Car.of("woni"); // pos: 0

        Car jun = Car.of("jun"); // pos: 0
        jun.moveForward(); // pos: 1

        Cars cars = Cars.of(List.of(pobi, woni, jun));

        // when
        List<String> winners = cars.findWinnerNames();

        // then
        // 순서는 상관없으므로 containsExactlyInAnyOrder 사용
        assertThat(winners).containsExactlyInAnyOrder("pobi", "jun");
    }

    @Test
    @DisplayName("모든 자동차가 전진하지 않았을 경우 모두를 공동 우승자로 반환한다.")
    void findWinners_all_zero_position() {
        // given
        Car pobi = Car.of("pobi"); // pos: 0
        Car woni = Car.of("woni"); // pos: 0
        Car jun = Car.of("jun"); // pos: 0

        Cars cars = Cars.of(List.of(pobi, woni, jun));

        // when
        List<String> winners = cars.findWinnerNames();

        // then
        assertThat(winners).containsExactlyInAnyOrder("pobi", "woni", "jun");
    }

    @Test
    @DisplayName("자동차가 1대일 경우, 해당 자동차가 단독 우승자이다.")
    void findWinners_single_car() {
        // given
        Car pobi = Car.of("pobi"); // pos: 0
        Cars cars = Cars.of(List.of(pobi));

        // when
        List<String> winners = cars.findWinnerNames();

        // then
        assertThat(winners).containsExactly("pobi");
    }

    @Test
    @DisplayName("자동차가 1대이고 전진했을 경우, 해당 자동차가 단독 우승자이다.")
    void findWinners_single_car_moved() {
        // given
        Car pobi = Car.of("pobi"); // pos: 0
        pobi.moveForward(); // pos: 1
        Cars cars = Cars.of(List.of(pobi));

        // when
        List<String> winners = cars.findWinnerNames();

        // then
        assertThat(winners).containsExactly("pobi");
    }

    @Test
    @DisplayName("자동차가 0대일 경우, 빈 우승자 리스트를 반환한다.")
    void findWinners_empty_car_list() {
        // given
        Cars cars = Cars.of(List.of()); // 빈 리스트

        // when
        List<String> winners = cars.findWinnerNames();

        // then
        assertThat(winners).isEmpty();
    }
}