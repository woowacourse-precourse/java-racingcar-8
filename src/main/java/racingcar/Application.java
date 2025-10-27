package racingcar;

import camp.nextstep.edu.missionutils.Randoms;
import racingcar.domain.Cars;
import racingcar.domain.RaceRules;
import racingcar.domain.RacingGame;
import racingcar.parse.InputParser;
import racingcar.view.OutputView;

import java.util.function.IntSupplier;

public class Application {
    public static void main(String[] args) {
        InputParser parser = new InputParser();
        OutputView out = new OutputView();

        Cars cars = parser.parseCars();
        int rounds = parser.parseRounds();

        IntSupplier numberGenerator = () -> Randoms.pickNumberInRange(RaceRules.RAND_MIN, RaceRules.RAND_MAX);
        RacingGame game = new RacingGame(numberGenerator, RaceRules.MOVE_THRESHOLD);

        out.printExecutionHeader();
        for (int i = 0; i < rounds; i++) {
            cars = game.playRound(cars);
            out.printRound(cars.renderLines());
            out.println();
        }
        out.printWinners(cars.winnersCsv());
    }
}