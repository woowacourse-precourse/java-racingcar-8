package racingcar.domain;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import racingcar.domain.event.OneRoundFinishEvent;
import racingcar.domain.event.OneRoundFinishListener;
import racingcar.domain.number.MoveNumberGenerator;
import racingcar.domain.number.RandomNumberGenerator;

import java.util.ArrayList;
import java.util.List;

import static org.assertj.core.api.Assertions.*;
import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.*;

class RacingGameTest {

    private RacingGame racingGame;
    private FakeListener fakeListener;

    private class FakeListener implements OneRoundFinishListener {
        int callCount = 0;

        @Override
        public void onRoundFinish(OneRoundFinishEvent event) {
            this.callCount++;
        }
    }


    @BeforeEach
    void setUp() {
        racingGame = new RacingGame(List.of("Pobi", "woni", "jun"), 3, new MoveNumberGenerator());
        fakeListener = new FakeListener();
    }

    @Test
    void RacingGame() {
        assertDoesNotThrow(() -> new RacingGame(List.of("Pobi", "woni", "jun"), 3, new MoveNumberGenerator()));
    }

    @Test
    void playGame() {
        racingGame.addListener(fakeListener);

        racingGame.playGame();

        assertThat(fakeListener.callCount).isEqualTo(3);
    }

    @Test
    void getWinnersNames() {
        racingGame.playGame();

        List<String> winnersNames = racingGame.getWinnersNames();

        assertThat(winnersNames)
                .containsExactlyInAnyOrder("Pobi", "woni", "jun");
    }
}