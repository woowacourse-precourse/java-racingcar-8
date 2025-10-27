package racingcar.domain;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

class RacingGameTest {

    private Car pobi;
    private Car woni;
    private Car jun;

    @BeforeEach
    void setUp() {
        pobi = new Car("pobi");
        woni = new Car("woni");
        jun = new Car("jun");
    }

    @Test
    @DisplayName("우승자가 한 명일 경우")
    void test_find_single_winner() {
        pobi.move(4); // pobi : -
        pobi.move(4); // pobi : --
        woni.move(4); // woni : -
        jun.move(4);  // jun : -

        RacingGame game = new RacingGame(List.of(pobi, woni, jun));

        assertThat(game.getWinners()).containsExactly("pobi");
    }

    @Test
    @DisplayName("우승자가 여러 명일 경우")
    void test_find_multiple_winners() {
        pobi.move(4); // pobi : -
        pobi.move(4); // pobi : --
        woni.move(4); // woni : -
        jun.move(4);  // jun : -
        jun.move(4);  // jun : --

        RacingGame game = new RacingGame(List.of(pobi, woni, jun));

        List<String> winners = game.getWinners();

        assertThat(winners).containsExactlyInAnyOrder("pobi", "jun");
    }
}