package racingcar.service;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;
import org.junit.jupiter.api.Test;
import racingcar.domain.entity.Car;
import racingcar.domain.entity.Cars;
import racingcar.domain.vo.Name;

class RefereeTest {

    @Test
    void 단일_우승자() {
        // given
        List<Name> names = List.of(new Name("A"), new Name("B"), new Name("C"));
        Cars cars = Cars.from(names);
        Car a = cars.getValues().get(0);
        Car b = cars.getValues().get(1);
        Car c = cars.getValues().get(2);
        a.moveIf(true);
        a.moveIf(true);
        b.moveIf(true);
        c.moveIf(true);

        Referee referee = new Referee();

        // when
        List<String> winners = referee.findWinners(cars);

        // then
        assertThat(winners).containsExactly("A");
    }

    @Test
    void 공동_우승자() {
        // given
        List<Name> names = List.of(new Name("A"), new Name("B"), new Name("C"));
        Cars cars = Cars.from(names);
        Car a = cars.getValues().get(0);
        Car b = cars.getValues().get(1);
        Car c = cars.getValues().get(2);
        a.moveIf(true);
        b.moveIf(true);
        c.moveIf(true);

        Referee referee = new Referee();

        // when
        List<String> winners = referee.findWinners(cars);

        // then
        assertThat(winners).containsExactlyInAnyOrder("A", "B", "C");
    }
}