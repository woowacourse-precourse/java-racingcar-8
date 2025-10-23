package racingcar.domain;

import java.util.ArrayList;
import java.util.List;
import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.Test;
import racingcar.domain.strategy.FixedMoveStrategy;

public class RacingCarManagerTest {
    @Test
    public void 자동차_개수가_1대_미만인_경우_예외가_발생한다() {
        Assertions.assertThatThrownBy(() -> RacingCarManager.from(List.of()))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    public void 자동차_개수가_1대_미만인_경우_예외가_발생한다2() {
        Assertions.assertThatThrownBy(() -> RacingCarManager.from(new ArrayList<>()))
                .isInstanceOf(IllegalArgumentException.class);
    }


    @Test
    public void 자동차_개수가_100대_초과인_경우_예외가_발생한다() {
        ArrayList<RacingCar> cars = new ArrayList<>();
        for (int i = 0; i < 101; i++) {
            cars.add(RacingCar.of(String.valueOf(i)));
        }
        Assertions.assertThatThrownBy(() -> RacingCarManager.from(cars))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    public void 자동차_이름이_중복된_경우_예외가_발생한다() {
        Assertions.assertThatThrownBy(
                        () -> RacingCarManager.from(List.of(RacingCar.of("1"), RacingCar.of("1"), RacingCar.of("2"))))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    public void 우승자는_여러명이_가능하다() {
        List<RacingCar> cars = List.of(
                RacingCar.withDistance("car1", 5, new FixedMoveStrategy(true)),
                RacingCar.withDistance("car2", 2, new FixedMoveStrategy(true)),
                RacingCar.withDistance("car3", 5, new FixedMoveStrategy(true))
        );

        RacingCarManager racingCarManager = RacingCarManager.from(cars);
        List<RacingCar> winner = racingCarManager.findWinner();
        Assertions.assertThat(winner.size()).isEqualTo(2);
    }

    @Test
    public void 거리가_모두_0이어도_우승자가_선정된다() {
        List<RacingCar> cars = List.of(
                RacingCar.withDistance("car1", 0, new FixedMoveStrategy(true)),
                RacingCar.withDistance("car2", 0, new FixedMoveStrategy(true)),
                RacingCar.withDistance("car3", 0, new FixedMoveStrategy(true))
        );

        RacingCarManager racingCarManager = RacingCarManager.from(cars);
        List<RacingCar> winner = racingCarManager.findWinner();
        Assertions.assertThat(winner.size()).isEqualTo(3);
    }

}
