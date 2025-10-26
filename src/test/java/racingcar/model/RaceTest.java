package racingcar.model;

import org.junit.jupiter.api.*;
import racingcar.model.raceRule.BasicRaceRule;
import racingcar.model.raceRule.RaceRule;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

@DisplayName("Race 테스트")
public class RaceTest {

    @Test
    @DisplayName("Race에서 move 메서드 및 우승자 결정에 대한 테스트")
    void valid_race() {
        List<Player> players = List.of(new Player("seo", 0), new Player("kim", 0), new Player("park", 0));
        RaceRule raceRule = new BasicRaceRule();
        Race validRace = new Race(players, raceRule);

        int[] randNums = {0,2,6};
        validRace.playOneRound(randNums);

        assertThat(players.get(0).getMoved()).isEqualTo(0);
        assertThat(players.get(1).getMoved()).isEqualTo(0);
        assertThat(players.get(2).getMoved()).isEqualTo(1);

        validRace.setWinners();

        assertThat(validRace.getWinners()).isEqualTo(List.of(players.get(2)));
    }

    @Test
    @DisplayName("players가 빈 경우 예외 처리")
    void invalid_when_players_empty() {
        assertThatThrownBy(() -> new Race(List.of(), new BasicRaceRule()))
                .isInstanceOf(IllegalArgumentException.class);
    }
}
