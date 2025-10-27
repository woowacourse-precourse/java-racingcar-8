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
}
