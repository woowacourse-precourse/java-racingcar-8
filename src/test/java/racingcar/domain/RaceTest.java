package racingcar.domain;

import camp.nextstep.edu.missionutils.test.NsTest;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.Collections;
import java.util.List;

import static camp.nextstep.edu.missionutils.test.Assertions.assertRandomNumberInRangeTest;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class RaceTest extends NsTest {

    @Test
    @DisplayName("시도할 횟수가 1 미만일 경우 예외를 발생시킨다.")
    void createRace_With_Invalid_Rounds_Should_Throw_Exception() {
        // given
        int invalidRounds = 0;

        // when & then
        assertThatThrownBy(() -> new Race(Collections.emptyList(), invalidRounds, 4))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    @DisplayName("한 라운드를 진행하면, 조건에 따라 자동차가 전진하거나 멈춘다.")
    void runRound_Should_Move_Cars_Based_On_Condition() {
        // given
        Car pobi = new Car("pobi");
        Car woni = new Car("woni");
        Race race = new Race(List.of(pobi, woni), 1, 4);

        // when
        assertRandomNumberInRangeTest(
                () -> {
                    race.runRound();
                    assertThat(pobi.getPosition()).isEqualTo(1);
                    assertThat(woni.getPosition()).isEqualTo(0);
                },
                4, 3 // pobi는 4를 받아 전진, woni는 3을 받아 정지
        );
    }

    @Override
    protected void runMain() {
        // NsTest를 상속받으면 runMain을 구현해야 함 (여기서는 사용하지 않음)
    }

    @Test
    @DisplayName("가장 많이 전진한 자동차가 한 명일 경우, 우승자는 한 명이다.")
    void findWinners_Should_Return_Single_Winner() {
        // given
        Car pobi = new Car("pobi");
        pobi.move(); pobi.move(); pobi.move(); // position: 3

        Car woni = new Car("woni");
        woni.move(); // position: 1

        Race race = new Race(List.of(pobi, woni), 1, 4);

        // when
        List<Car> winners = race.findWinners();

        // then
        assertThat(winners).hasSize(1);
        assertThat(winners.get(0).getName()).isEqualTo("pobi");
    }

    @Test
    @DisplayName("가장 많이 전진한 자동차가 여러 명일 경우, 모든 우승자를 반환한다.")
    void findWinners_Should_Return_Multiple_Winners() {
        // given
        Car pobi = new Car("pobi");
        pobi.move(); pobi.move(); // position: 2

        Car woni = new Car("woni");
        woni.move(); // position: 1

        Car jun = new Car("jun");
        jun.move(); jun.move(); // position: 2

        Race race = new Race(List.of(pobi, woni, jun), 1, 4);

        // when
        List<Car> winners = race.findWinners();

        // then
        assertThat(winners).hasSize(2);
        assertThat(winners)
                .extracting(Car::getName)
                .containsExactlyInAnyOrder("pobi", "jun");
    }
}
