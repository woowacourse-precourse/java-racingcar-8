package racingcar;

import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

public class GameTest {
    @Test
    public void testSingleSimulation() {
        var testSimulation = new RandomNumberGeneratorForTests(3,4,3,3,4,3,4,3,3);
        List<String> carNames = new ArrayList<String>();
        carNames.add("pobi");
        carNames.add("loopy");
        carNames.add("eddie");
        var testGame = new Game(carNames, testSimulation);

        for (int i = 0; i < 3; i ++){
            testGame.simulateSingleRound();
        }

        assertThat(testGame)
                .extracting("maxDist")
                .isEqualTo(2);
        assertThat(testGame.getCarList())
                .extracting(Car::getDist)
                .containsExactly(1,2,0);
    }
}
