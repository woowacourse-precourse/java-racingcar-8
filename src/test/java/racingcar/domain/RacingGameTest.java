package racingcar.domain;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

class RacingGameTest {

    @Test
    @DisplayName("경주 게임 생성 시 자동차 목록이 생성되어야 한다")
    void createRacingGame() {
        List<String> carNames = List.of("pobi", "woni", "jun");
        RacingGame game = new RacingGame(carNames, 5);

        assertThat(game.getCars()).hasSize(3);
    }

    @Test
    @DisplayName("전체 라운드 수를 반환해야 한다")
    void getTotalRounds() {
        List<String> carNames = List.of("pobi", "woni");
        RacingGame game = new RacingGame(carNames, 5);

        assertThat(game.getTotalRounds()).isEqualTo(5);
    }

    @Test
    @DisplayName("한 라운드 진행 후 자동차들의 위치가 변경될 수 있다")
    void playOneRound() {
        List<String> carNames = List.of("pobi", "woni");
        RacingGame game = new RacingGame(carNames, 1);

        game.playRound();
        List<Car> cars = game.getCars();

        assertThat(cars).isNotEmpty();
    }

    @Test
    @DisplayName("우승자를 찾을 수 있어야 한다")
    void findWinners() {
        List<String> carNames = List.of("pobi");
        RacingGame game = new RacingGame(carNames, 1);

        game.playRound();
        List<String> winners = game.getWinners();

        assertThat(winners).contains("pobi");
    }

    @Test
    @DisplayName("공동 우승자가 여러 명일 수 있다")
    void findMultipleWinners() {
        List<String> carNames = List.of("pobi", "woni");
        RacingGame game = new RacingGame(carNames, 0);

        List<String> winners = game.getWinners();

        assertThat(winners).containsExactlyInAnyOrder("pobi", "woni");
    }
}