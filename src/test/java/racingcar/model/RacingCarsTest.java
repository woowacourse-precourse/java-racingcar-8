package racingcar.model;


import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class RacingCarsTest {


    @Test
    @DisplayName("우승을 혼자 했을 시 테스트")
    void findAloneWinner() {
        RacingCars racingCars = RacingCars.from(List.of("pobi", "RPG", "hada"));

        // 상태 직접 조작=
        racingCars.getRacingCars().get(0).move(9);
        racingCars.getRacingCars().get(0).move(6);
        racingCars.getRacingCars().get(1).move(5);
        racingCars.getRacingCars().get(2).move(3);

        List<String> winners = racingCars.findWinner();

        assertThat(winners.toString()).contains("pobi");
        assertThat(winners.toString()).doesNotContain("RPG", "hada");
    }

    @Test
    @DisplayName("공동 우승자 테스트")
    void findBothWinner() {
        RacingCars racingCars = RacingCars.from(List.of("pobi", "RPG"));

        racingCars.getRacingCars().get(0).move(4);
        racingCars.getRacingCars().get(1).move(4);

        List<String> winners = racingCars.findWinner();

        assertThat(winners.toString()).contains("pobi", "RPG");
    }
}