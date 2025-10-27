package test.java.racingcar;

import main.java.racingcar.RacingGame;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class RacingGameTest {

    @Test
    @DisplayName("자동차 경주 게임 생성")
    void createRacingGame() {
        String[] carNames = {"pobi", "woni", "jun"};
        RacingGame game = new RacingGame(carNames);
        assertThat(game).isNotNull();
    }

    @Test
    @DisplayName("우승자 확인 - 단독 우승")
    void getWinners_Single() {
        String[] carNames = {"pobi"};
        RacingGame game = new RacingGame(carNames);
        game.start(1);

        String[] winners = game.getWinners();
        assertThat(winners).hasSize(1);
        assertThat(winners).contains("pobi");
    }

    @Test
    @DisplayName("우승자 확인 - 여러 자동차")
    void getWinners_Multiple() {
        String[] carNames = {"pobi", "woni", "jun"};
        RacingGame game = new RacingGame(carNames);
        game.start(5);

        String[] winners = game.getWinners();
        // 적어도 한 명의 우승자는 있어야 함
        assertThat(winners).isNotEmpty();
        // 모든 우승자는 입력한 자동차 중 하나여야 함
        assertThat(winners).allMatch(winner ->
                winner.equals("pobi") || winner.equals("woni") || winner.equals("jun")
        );
    }

    @Test
    @DisplayName("경주 진행 - 0회")
    void start_ZeroTrial() {
        String[] carNames = {"pobi", "woni"};
        RacingGame game = new RacingGame(carNames);
        game.start(0);

        String[] winners = game.getWinners();
        // 0회 진행 시 모두 위치가 0이므로 모두 우승자
        assertThat(winners).hasSize(2);
    }
}