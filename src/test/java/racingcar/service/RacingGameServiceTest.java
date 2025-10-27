package racingcar.service;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import racingcar.domain.Car;
import racingcar.domain.Cars;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

class RacingGameServiceTest {

    @DisplayName("가장 멀리 간 자동차가 한 대면 그 자동차만 우승자로 반환")
    @Test
    void 단독_우승() {
        // given
        Car pobi = new Car("pobi");
        Car woni = new Car("woni");

        // pobi 이동 2칸
        pobi.moveIfPossible(4);
        pobi.moveIfPossible(7);

        // jun 이동 1칸
        woni.moveIfPossible(9);

        Cars cars = new Cars(List.of(pobi, woni));

        RacingGameService service = new RacingGameService();

        // when
        List<String> winners = service.getWinners(cars);

        // then
        // pobi만 최대 position이므로 pobi만 우승
        assertThat(winners).containsExactly("pobi");
    }

    @DisplayName("가장 멀리 간 자동차가 여러 대면 공동 우승 전부 반환")
    @Test
    void 공동_우승() {
        // given
        Car pobi = new Car("pobi");
        Car woni = new Car("woni");
        Car jun = new Car("jun");

        // pobi 2칸
        pobi.moveIfPossible(5);
        pobi.moveIfPossible(9);

        // woni 1칸
        woni.moveIfPossible(6);

        // jun 2칸
        jun.moveIfPossible(8);
        jun.moveIfPossible(4);

        Cars cars = new Cars(List.of(pobi, woni, jun));

        RacingGameService service = new RacingGameService();

        // when
        List<String> winners = service.getWinners(cars);

        // then
        // pobi, jun은 최대 position으로 동일
        assertThat(winners).containsExactlyInAnyOrder("pobi", "jun");
    }
}