package racingcar.model;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import racingcar.util.RandomNumberGeneratorInterface;
import racingcar.util.MockNumberGenerator;

import java.util.Arrays;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class RacingGameTest {

    private final List<String> names = Arrays.asList("pobi", "woni", "jun");

    @Test
    void createGame_test() {
        RacingGame game = RacingGame.createGame(names, 5);
        assertThat(game.getCars()).hasSize(3);
        assertThat(game.getCurrentRound()).isEqualTo(0);
        assertThat(game).isInstanceOf(RacingGame.class);
    }

    @Test
    void getCars_test() {
        RacingGame game = RacingGame.createGame(names, 5);
        assertThat(game.getCars()).hasSize(3);
        assertThat(game.getCars().get(0)).isInstanceOf(Car.class);
        assertThat(game.getCars().get(0).getName()).isEqualTo("pobi");
        assertThat(game.getCars().get(1).getName()).isEqualTo("woni");
        assertThat(game.getCars().get(2).getName()).isEqualTo("jun");
    }


    @Test
    void playRound_test() {
        MockNumberGenerator mockGenerator = new MockNumberGenerator(4,8,1);
        RacingGame game = RacingGame.createGame(names, 1, mockGenerator);

        game.playRound();

        assertThat(game.getCurrentRound()).isEqualTo(1);
    }

    @Test
    void getWinners_test() {
        RacingGame game = RacingGame.createGame(Arrays.asList("A", "B"), 1);
        List<Car> cars = game.getCars();

        game.playRound();

        cars.get(0).move(8);
        cars.get(0).move(9);

        // A만 우승
        assertThat(game.getWinners().getFirst().getName()).isEqualTo("A");
    }

    @Test
    void getWinners_multi_test() {
        RacingGame game = RacingGame.createGame(Arrays.asList("A", "B", "C"), 1);
        List<Car> cars = game.getCars();

        game.playRound();

        if (cars.get(0).getPosition() == 0) cars.get(0).move(9);
        if (cars.get(1).getPosition() == 0) cars.get(1).move(9);
        if (cars.get(2).getPosition() == 0) cars.get(2).move(9);

        game.updateLeads();

        // A, C 공동 우승
        assertThat(game.getWinners()).extracting("name").containsExactlyInAnyOrder("A", "B", "C");
    }

    @Test
    void getWinners_GameNotEnded_Exception() {
        RacingGame game = RacingGame.createGame(names, 5);

        // 현재 라운드 0 / 총 라운드 5
        assertThatThrownBy(game::getWinners)
                .isInstanceOf(IllegalStateException.class)
                .hasMessageContaining("game is not ended");
    }
}