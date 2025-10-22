package racingcar;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;

import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

public class RacingGameTest {

    @Test
    public void testDetermineWinner() {
        RacingGame game = new RacingGame();

        List<Pair<String, Integer>> cars = new ArrayList<>();
        cars.add(new Pair<>("pobi", 3));
        cars.add(new Pair<>("woni", 1));
        cars.add(new Pair<>("jun", 0));
        List<String> winnersAnswer = new ArrayList<>();
        winnersAnswer.add("pobi");


        List<String> winners = game.determineWinners(cars);

        assertThat(winners).isEqualTo(winnersAnswer);

        List<Pair<String, Integer>> carsJoint = new ArrayList<>();
        carsJoint.add(new Pair<>("pobi", 3));
        carsJoint.add(new Pair<>("woni", 3));
        carsJoint.add(new Pair<>("jun", 1));
        List<String> jointWinnersAnswer = new ArrayList<>();
        jointWinnersAnswer.add("pobi");
        jointWinnersAnswer.add("woni");

        List<String> jointWinners = game.determineWinners(carsJoint);

        assertThat(jointWinners).isEqualTo(jointWinnersAnswer);

    }
}
